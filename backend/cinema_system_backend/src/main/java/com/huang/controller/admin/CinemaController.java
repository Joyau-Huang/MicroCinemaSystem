package com.huang.controller.admin;

import com.huang.constant.ErrorMessage;
import com.huang.constant.RedisKeyConstants;
import com.huang.entity.dto.AddCinemaDto;
import com.huang.entity.dto.CinemaParamsDto;
import com.huang.entity.dto.ModifyCinemaStatusDto;
import com.huang.entity.pojo.Cinema;
import com.huang.entity.result.Result;
import com.huang.exception.CustomException;
import com.huang.exception.FileUploadException;
import com.huang.exception.ParamsException;
import com.huang.service.CinemaService;
import com.huang.service.MovieHallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 影院（影厅）管理
 */
@RestController
@RequestMapping("/admin/cinema")
public class CinemaController {
    @Autowired
    private CinemaService cinemaService;
    @Autowired
    private MovieHallService mhService;
    @Autowired
    private StringRedisTemplate redisTemplate;
    @GetMapping
    public Result getCinemaList() {
        List<Cinema> cinemas = cinemaService.getAll();
        return Result.success(cinemas);
    }

    /**
     * 条件查询
     */
    @PostMapping("/query")
    public Result queryByCondition(@RequestBody CinemaParamsDto dto) {
        List<Cinema> cinemas = cinemaService.queryByCondition(dto);
        return Result.success(cinemas);
    }
    /**
     * 文件上传到oss的movieHall文件夹
     */
    @PostMapping("/picUpload")
    public Result<String> uploadPic(@RequestParam MultipartFile file) {
        String url = null;
        try {
            url = cinemaService.uploadPic(file);
        } catch (Exception e) {
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        return Result.success(url);
    }
    /**
     * 新增影厅
     */
    @PostMapping("/add")
    public Result addCinema(@RequestBody AddCinemaDto dto) {
        cinemaService.addCinema(dto);
        clearChinaMapDataWithRedis();
        return Result.accomplish();
    }
    /**
     * 修改店铺状态
     */
    @PostMapping("/close")
    public Result closeShop(@RequestBody ModifyCinemaStatusDto dto) {
        if(dto == null) {
            throw new ParamsException(ErrorMessage.paramsIll);
        }
        Integer id = dto.getId();
        Integer status = dto.getStatus();
        // 这里，新增的影厅默认是关闭的，因为没有分配管理员，这里如果想修改状态为打开，必须确保该影厅必须已经分配了管理员
        if(status == 1) {
            Integer adminId = mhService.getAdminIdByMovieHall(dto.getId());
            if(adminId == null) {
                throw new CustomException("请先为该影厅分配管理员");
            }
        }
        cinemaService.modifyStatusById(id, status);
        clearChinaMapDataWithRedis();  // 清除缓存数据
        return Result.accomplish();
    }
    /**
     * 查询一条数据
     */
    @GetMapping("/{id}")
    public Result<Cinema> selectOne(@PathVariable Integer id){
        Cinema c = cinemaService.selectOneById(id);
        return Result.success(c);
    }

    /**
     * 修改影厅数据
     */
    @PostMapping("/update")
    public Result updateCinema(@RequestBody AddCinemaDto dto) {
        cinemaService.updateCinema(dto);
        return Result.accomplish();
    }
    /**
     * 删除一条数据
     */
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        cinemaService.deleteById(id);
        return Result.accomplish();
    }

    /**
     * 清除redis中的关于地图数据统计的缓存
     */
    private void clearChinaMapDataWithRedis(){
        String keySuffix = "chinaMap";
        String key = RedisKeyConstants.dataStatisticsKeyPrefix + keySuffix;
        redisTemplate.delete(key);
    }
}
