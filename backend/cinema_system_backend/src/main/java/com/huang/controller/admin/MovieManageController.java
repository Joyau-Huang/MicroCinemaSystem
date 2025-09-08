package com.huang.controller.admin;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.huang.constant.ErrorMessage;
import com.huang.constant.FileNameConstant;
import com.huang.entity.dto.CommonPageDto;
import com.huang.entity.dto.MovieParamsDto;
import com.huang.entity.pojo.Movie;
import com.huang.entity.pojo.MovieRegion;
import com.huang.entity.pojo.MovieType;
import com.huang.entity.pojo.Partner;
import com.huang.entity.result.PageResult;
import com.huang.entity.result.Result;
import com.huang.exception.FileUploadException;
import com.huang.mapper.MovieMapper;
import com.huang.service.MovieService;
import com.huang.utils.DateUtil;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/**
 * 电影资源管理接口
 * 包含：
 * 电影管理
 * 类型管理
 * 地区管理
 * 合作方管理
 * ...
 */
@RestController
@RequestMapping("/admin/movie")
@Slf4j
public class MovieManageController {
    @Autowired
    private MovieService movieService;
    @Autowired
    private MovieMapper movieMapper;
    /**
     * 获取所有电影信息， 带分页
     * ----------不能携带查询参数，该接口已弃用---------
     */
    @GetMapping
    public Result<PageResult<List<Movie>>> list(CommonPageDto dto) {
        PageResult<List<Movie>> res = movieService.list(dto);
        return Result.success(res);
    }

    /**
     * 多条件查询 + 分页查询  返回电影数据
     */
    @PostMapping("/movieList")
    public Result<PageResult<List<Movie>>> getMovieListByParams(@RequestBody MovieParamsDto dto){
        PageResult<List<Movie>> pr = movieService.queryByCondition(dto);
        return Result.success(pr);
    }

    /**
     * 获取所有电影类型数据
     */
    @GetMapping("/typeList")
    public Result<List<MovieType>> getAllType() {
        List<MovieType> list =  movieService.getAllTypeData();
        return  Result.success(list);
    }
    /**
     * 获取所有电影地区数据
     */
    @GetMapping("/regionList")
    public Result<List<MovieRegion>> getAllRegion() {
        return Result.success(movieService.getAllRegionData());
    }

    /**
     * 获取所有合作方数据
     */
    @GetMapping("/partnerList")
    public Result<List<Partner>> getAllPartner() {
        List<Partner> list = movieService.getAllPartnerData();
        return Result.success(list);
    }

    /**
     * 上传一张电影海报
     * 到海报文件夹中
     */
    @PostMapping("/uploadPoster")
    public Result<String> uploadPoster(@RequestParam MultipartFile file) {
        String url = null;
        try {
            // url = movieService.uploadPoster(file);
            Future<String> stringFuture = movieService.uploadPosterAsync(file);
            url = stringFuture.get();
        } catch (Exception e) {
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        System.out.println(url);
        return Result.success(url);
    }

    /**
     * 添加单部电影
     */
    @PostMapping("/addSingleMovie")
    public Result addSingleMovie(@RequestBody Movie movie) {
        movieService.addMovie(movie);
        return Result.accomplish();
    }
    /**
     * 查询一部电影的所有信息
     */
    // todo: 后期可以给这个方法加上缓存
    @GetMapping("/{id}")
    public Result<Movie> selectMovieDetail(@PathVariable Integer id) {
        Movie movie = movieService.getMovieById(id);
        return Result.success(movie);
    }

    /**
     * 修改一部电影的信息
     */
    @PostMapping("/update")
    public Result modifyMovieInfo(@RequestBody Movie movie) {
        movieService.updateMovie(movie);
        return Result.accomplish();
    }
    /**
     * 删除一条电影数据
     */
    @DeleteMapping("/{id}")
    public Result deleteSingleMovie(@PathVariable Integer id) {
        movieService.deleteMovieById(id);
        return Result.accomplish();
    }

    /**
     * 批量删除电影
     */
    @DeleteMapping("/batchDelete/{ids}")
    public Result batchDeleteMovie(@PathVariable Integer[] ids){
        movieService.batchDeleteMovie(ids);
        return Result.accomplish();
    }

    /**
     * 导出全部数据
     */
    @PostMapping("/exportAll")
    public void exportAllData(HttpServletResponse response) {
        List<Movie> movies = movieMapper.getAllMovie();  // 拿到数据
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String filename = DateUtil.getDateTimeToFileStr(FileNameConstant.MovieReportPrefix); // 文件名尽量使用英文，防止乱码
        String extension = FileNameConstant.ReportCommonExtension;
        response.setHeader("Content-Disposition", "attachment;filename=" + filename + extension);
        ExcelWriter writer = ExcelUtil.getWriter(); // 创建xls文件
        // 设置表格标题， 15表示合并16行（movie共16个字段）
        writer.merge(15, "电影数据报表");
        writer.write(movies, true); // 写入集合数据，强制输出标题
        try {
            ServletOutputStream os = response.getOutputStream();
            writer.flush(os, true);
            writer.close();
            os.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 导出选中的数据
     */
    @PostMapping("/exportSelectedData/{ids}")
    public void exportSelectedData(@PathVariable Integer[] ids, HttpServletResponse response) {
        List<Movie> movies = movieMapper.getMovieListByIds(ids);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String filename = DateUtil.getDateTimeToFileStr(FileNameConstant.MovieReportPrefix); // 文件名尽量使用英文，防止乱码
        String extension = FileNameConstant.ReportCommonExtension;
        response.setHeader("Content-Disposition", "attachment;filename=" + filename + extension);
        ExcelWriter writer = ExcelUtil.getWriter(); // 创建xls文件
        // 设置表格标题， 15表示合并16行（movie共16个字段）
        writer.merge(15, "电影数据报表");
        writer.write(movies, true); // 写入集合数据，强制输出标题
        try {
            ServletOutputStream os = response.getOutputStream();
            writer.flush(os, true);
            writer.close();
            os.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 批量导入电影数据
     */
    @PostMapping("/batchImport")
    public Result batchImport(@RequestParam MultipartFile file) {
        if (file.isEmpty()) {
            return Result.fail("文件不能为空");
        }
        try {
            // 使用 Hutool 读取 Excel 文件
            ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
            List<Movie> movies = reader.readAll(Movie.class);
            movieService.batchInsertMovie(movies);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Result.accomplish();
    }



    /**
     * 测试文件下载
     * ----------该接口无实际作用----------
     * 空返回
     */
    @PostMapping("/testDownload")
    public void testDownLoad(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String filename = DateUtil.getDateTimeToFileStr("MovieDataReport"); // 文件名尽量使用英文，防止乱码
        String extension = ".xlsx";
        // response.setHeader("Content-Disposition","attachment;filename=" + filename + extension);
        response.setHeader("Content-Disposition","attachment;filename=" + filename + extension);
        ExcelWriter writer = ExcelUtil.getWriter(true); // true表示创建xlsx文件
        List<String> row1 = CollUtil.newArrayList("aa", "bb", "cc", "dd");
        List<String> row2 = CollUtil.newArrayList("aa1", "bb1", "cc1", "dd1");
        List<String> row3 = CollUtil.newArrayList("aa2", "bb2", "cc2", "dd2");
        List<String> row4 = CollUtil.newArrayList("aa3", "bb3", "cc3", "dd3");
        List<String> row5 = CollUtil.newArrayList("aa4", "bb4", "cc4", "dd4");

        List<List<String>> rows = CollUtil.newArrayList(row1, row2, row3, row4, row5);
        // 写出数据
        writer.merge(3, "测试文件");
        writer.write(rows, true);
        ServletOutputStream out = response.getOutputStream(); // 输出流
        writer.flush(out, true);
        writer.close();
        IoUtil.close(out);
    }
}
