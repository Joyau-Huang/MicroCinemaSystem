package com.huang.service.impl;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.lang.UUID;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.huang.constant.ErrorMessage;
import com.huang.constant.FileNameConstant;
import com.huang.constant.OssBucketConstants;
import com.huang.entity.dto.CommonPageDto;
import com.huang.entity.dto.MovieParamsDto;
import com.huang.entity.dto.UserMovieFilterDto;
import com.huang.entity.pojo.*;
import com.huang.entity.result.PageResult;
import com.huang.entity.vo.UserMovieVo;
import com.huang.exception.FileUploadException;
import com.huang.exception.ParamsException;
import com.huang.mapper.MovieMapper;
import com.huang.service.MovieService;
import com.huang.utils.AliYunOssUtil;
import com.huang.utils.DateUtil;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.ibatis.annotations.Param;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class MovieServiceImpl implements MovieService, DisposableBean {
    @Autowired
    private MovieMapper movieMapper;
    // 创建一个单线程的线程池，用于上传文件
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    /**
     * 不带条件的分页查询
     * ------该方法已弃用
     */
    @Override
    public PageResult<List<Movie>> list(CommonPageDto dto) {
        // 简单参数合法性校验
        if (dto == null) {
            throw new ParamsException(ErrorMessage.paramsIll);
        }
        PageHelper.startPage(dto.getCurrentPage(), dto.getPageSize());
        Page<Movie> page = movieMapper.list();  // 查询所有数据
        PageResult<List<Movie>> ps = new PageResult<>();
        ps.setTotal(page.getTotal());
        ps.setData(page.getResult());
        return ps;
    }

    /**
     * 电影数据的条件 + 分页查询
     */
    @Override
    public PageResult<List<Movie>> queryByCondition(MovieParamsDto dto) {
        PageHelper.startPage(dto.getCurrentPage(), dto.getPageSize());
        // 条件查询
        List<Movie> movies = movieMapper.selectByCondition(dto);
        PageInfo<Movie> pageInfo = new PageInfo<>(movies);
        PageResult<List<Movie>> pr = new PageResult<>();
        pr.setTotal(pageInfo.getTotal());
        pr.setData(pageInfo.getList());
        return pr;
    }


    /**
     * 获取所有电影类型的全部数据
     * 这里是为了简单，直接将操作电影类型表的操作，也写在了操纵movie表的service中
     */
    @Override
    public List<MovieType> getAllTypeData() {
        return movieMapper.getTypeList();
    }

    /**
     * 获取所有电影地区的全部数据
     * 这里是为了简单，直接将操作电影地区表的操作，也写在了操纵movie表的service中
     */
    @Override
    public List<MovieRegion> getAllRegionData() {
        return movieMapper.getRegionList();
    }

    /**
     * 获取所有的电影合作方数据
     */
    @Override
    public List<Partner> getAllPartnerData() {
        return movieMapper.getPartnerList();
    }



    // 关闭线程池的方法，在服务关闭时调用
    public void shutdown() {
        executorService.shutdown();
    }
    // 在 Spring Boot 应用关闭时，Spring 框架会自动调用 destroy() 方法,该方法来自于DisposableBean 接口
    // 在整个应用程序关闭时，才关闭线程池，否则提前关闭线程池会导致新提交的任务将无法被执行，会抛出 RejectedExecutionException 异常
    @Override
    public void destroy() throws Exception {
        shutdown();
    }
    /**
     * 上传海报到阿里云
     *
     * @param file 上传的文件
     * @return 文件的路径
     */
    @Override
    public String uploadPoster(MultipartFile file) throws Exception {
        String prefix = OssBucketConstants.movie_poster_path;
        return uploadToAliYunOss(file, prefix);
    }
    /**
     * 异步上传单个文件的方法
     * @param file 要上传的文件
     * @return 包含上传结果的 Future 对象
     */
    public Future<String> uploadPosterAsync(MultipartFile file) {
        // 提交一个 Callable 任务到线程池
        return executorService.submit(() -> {
            try {
                return uploadPoster(file);
            } catch (Exception e) {
                // 若上传过程中出现异常，将异常抛出
                throw new ExecutionException(e);
            }
        });
    }

    /**
     * 添加一部电影到数据库
     */
    @Override
    public void addMovie(Movie movie) {
        // 给冗余字段赋值,下面三个id前端设置了必传，故不为空
        Integer typeId = movie.getTypeId();
        Integer regionId = movie.getRegionId();
        Integer partnerId = movie.getPartnerId();
        String region = movieMapper.getRegionByRegionId(regionId);
        String type = movieMapper.getTypeByTypeId(typeId);
        String partner = movieMapper.getPartnerByPid(partnerId);
        movie.setRegion(region);
        movie.setType(type);
        movie.setPartner(partner);
        movie.setCount(0);  // 默认新增的电影0人观看
        movieMapper.add(movie);
    }

    /**
     * 根据id获取电影信息
     */
    @Override
    public Movie getMovieById(Integer id) {
        return movieMapper.getMovieById(id);
    }

    /**
     * 修改某部电影的数据
     */
    @Override
    public void updateMovie(Movie movie) {
        // 设置冗余字段的值
        movie.setType(movieMapper.getTypeByTypeId(movie.getTypeId()));
        movie.setRegion(movieMapper.getRegionByRegionId(movie.getRegionId()));
        movie.setPartner(movieMapper.getPartnerByPid(movie.getPartnerId()));
        // 修改
        movieMapper.update(movie);
    }


    /**
     * 文件上传到阿里云
     *
     * @param file   文件
     * @param prefix 路径前缀（文件夹）
     */
    private String uploadToAliYunOss(MultipartFile file, String prefix) throws Exception {
        if (file == null) {
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        String filename = file.getOriginalFilename();
        String newFilename;
        if (filename == null) {
            newFilename = UUID.randomUUID().toString();
        } else {
            int lastIndex = filename.lastIndexOf(".");
            String suffix = filename.substring(lastIndex);
            if (".mp4".equals(suffix)) {
                newFilename = prefix + OssBucketConstants.video_path + UUID.randomUUID() + suffix;
            } else {
                newFilename = prefix + UUID.randomUUID().toString() + suffix;
            }
        }
        String url = AliYunOssUtil.uploadFile(newFilename, file.getInputStream());
        return url;
    }


    /**
     * 根据id删除电影
     * 要删除该电影所对应的影评
     */
    @Override
    @Transactional
    public void deleteMovieById(Integer id) {
        movieMapper.deleteById(id);
        movieMapper.deleteMovieReviewByMovieId(id);
    }

    /**
     * 批量删除电影数据
     * 还需要删除电影对应的评论
     */
    @Override
    @Transactional
    public void batchDeleteMovie(Integer[] ids) {
        movieMapper.batchDelete(ids);  // 批量删除电影数据
        // 逐条删除影评数据
        for (Integer id : ids) {
            movieMapper.deleteMovieReviewByMovieId(id);
        }
    }

    /**
     * 报表导入
     * 电影数据的批量添加
     */
    @Override
    public void batchInsertMovie(List<Movie> movies) {
        movieMapper.batchAddMovie(movies);
    }

    /**
     * 用户端电影数据分页查询
     */
    @Override
    public List<UserMovieVo> selectMovieByLimit(Integer startIndex, Integer pageSize) {
        return movieMapper.selectMovieByLimit(startIndex, pageSize);
    }

    /**
     * 添加一条影评
     */
    @Override
    public void addComment(MovieComment comment) {
        comment.setCreateTime(LocalDateTime.now());
        movieMapper.insertComment(comment);
    }

    /**
     * 获取一个电影下的所有评论
     * 根评论 + 子评论
     */
    @Override
    public List<MovieComment> getAllComment(Integer movieId) {
        // 获取该电影的全部评论
        List<MovieComment> comments =  movieMapper.getAllMovieComment(movieId);
        // 获取所有根评论（pid为null的评论）
        List<MovieComment> rootComments = comments.stream().filter(s -> s.getPid() == null).toList();
        // 依次遍历根评论，给每个根评论设置子评论
        for (MovieComment rootComment : rootComments) {
            Integer pid = rootComment.getId();  // 根评论的id为子评论的pid
            List<MovieComment> childrenComments = getChildrenByPid(comments, pid);
            Collections.reverse(childrenComments);   // 子评论需要倒序输出，因为之前是按照发表时间倒序的，而子评论是正序，即先发表的在前面
            rootComment.setChildren(childrenComments);
        }
        return rootComments;
    }

    /**
     * 条件 + 分页 + 排序
     */
    @Override
    public List<UserMovieVo> selectMovieByFilter(UserMovieFilterDto dto) {
        Integer ordered = dto.getOrdered();
        List<UserMovieVo> list = new ArrayList<>();
        if(ordered == 1) {
            // 按照最热排序
            list = movieMapper.selectByFilterAndOrderByCount(dto);
        }else if(ordered == 2){
            // 按照最新排序
            list = movieMapper.selectByFilterAndOrderByYear(dto);
        }else {
            // 按照高分好评排序
            list = movieMapper.selectByFilterAndOrderByScore(dto);
        }
        return list;
    }

    /**
     * count + 1
     */
    @Override
    public void updateCountById(Integer movieId) {
        Movie movie = movieMapper.getMovieById(movieId);
        if(movie == null) {
            // 用户自选则不加
            return;
        }
        Integer count = movie.getCount();
        count++; // 自增1
        movieMapper.updateCountById(count, movieId);
    }


    /**
     * 关键词匹配
     */
    @Override
    public List<UserMovieVo> queryByWord(String word) {
        return movieMapper.selectByWord(word);
    }

    /**
     * 获取一个用户对某部电影的评分数据
     */
    @Override
    public BigDecimal getUserRateByMovieId(Integer userId, Integer movieId) {
        BigDecimal rate = BigDecimal.ZERO;
        BigDecimal temp = movieMapper.getUserRate(userId, movieId);
        if(temp != null) {
            rate = temp;
        }
        return rate;
    }

    /**
     * 某个用户为某部电影添加评分数据
     */
    @Override
    @Transactional
    public void addMovieRate(Integer userId, Integer movieId, BigDecimal rate) {
        // 判断该用户是否已经进行过评分
        BigDecimal userRate = movieMapper.getUserRate(userId, movieId);
        if(userRate != null) {
            // 进行过评分操作，跟新该用户对该电影的评分（根据userId和movieId可以唯一确定一条评分数据）
            movieMapper.updateRate(userId, movieId, rate);
        }else {
            // 没有进行过评分，直接新增
            movieMapper.addRate(userId, movieId, rate);
        }
        // 重新计算该电影的本店用户评分的平均分
        BigDecimal avg = movieMapper.getAvgRateByMovieId(movieId);
        // 更新电影表中该电影的评分数据
        movieMapper.updateMovieAvgRate(movieId, avg);
    }

    /**
     * 获取全部演员推荐
     */
    @Override
    public List<MovieActor> getAllActorData() {
        return movieMapper.getActorList();
    }

    @Override
    public void deleteActorById(Integer id) {
        movieMapper.deleteActorById(id);
    }

    /**
     * 新增一个演员推荐
     */
    @Override
    public void addActor(String name) {
        movieMapper.addActor(name);
    }

    /**
     * 返回一个集合中pid等于某个值的所有记录
     */
    private List<MovieComment> getChildrenByPid(List<MovieComment> comments, Integer pid){
        List<MovieComment> children = new ArrayList<>();
        for (MovieComment comment : comments) {
            if(pid.equals(comment.getPid())) {
                children.add(comment);
            }
        }
        return children;
    }


}
