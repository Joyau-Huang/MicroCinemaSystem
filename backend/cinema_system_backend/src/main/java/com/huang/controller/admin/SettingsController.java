package com.huang.controller.admin;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.huang.constant.ErrorMessage;
import com.huang.entity.dto.LbtDto;
import com.huang.entity.pojo.MovieActor;
import com.huang.entity.pojo.Notice;
import com.huang.entity.pojo.SensitiveWord;
import com.huang.entity.result.Result;
import com.huang.exception.FileUploadException;
import com.huang.service.MovieService;
import com.huang.service.SettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/admin/settings")
public class SettingsController {
    @Autowired
    private SettingService settingService;
    @Autowired
    private MovieService movieService;

    @GetMapping("/keyWordList")
    public Result<List<SensitiveWord>> getAllWord() {
        List<SensitiveWord> keywords = settingService.getAllSensitiveWord();
        return Result.success(keywords);
    }
    @GetMapping("/addKeyword")
    public Result addNewKeyWord(@RequestParam String words) {
        settingService.addKeyword(words);
        return Result.accomplish();
    }
    @DeleteMapping("/deleteKeyword/{id}")
    public Result deleteKeyWord(@PathVariable Integer id) {
        settingService.deleteKeywordById(id);
        return Result.accomplish();
    }
    /**
     * 关键词使用报表批量导入
     */
    @PostMapping("/batchImportKeyword")
    public Result batchImportKeyWord(@RequestParam MultipartFile file) {
        settingService.importKeyWord(file);
        return Result.accomplish();
    }

    /**
     * 删除全部敏感词
     */
    @DeleteMapping("/deleteAllKeyword")
    public Result deleteAllKeywords(){
        settingService.deleteAllKeyWord();
        return Result.accomplish();
    }
    /**
     * 上传一张轮播图
     */
    @PostMapping("/uploadLbtImage")
    public Result<String> uploadLbtImage(@RequestPart MultipartFile file){
        String url = null;
        try{
            url = settingService.uploadImg(file);
        }catch (Exception e) {
            e.printStackTrace();
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        return Result.success(url);
    }
    /**
     * 保存轮播图列表
     */
    @PostMapping("/saveLbt")
    public Result saveLbt(@RequestBody List<LbtDto> list) {
        settingService.saveLbtSettings(list);
        return Result.accomplish();
    }
    /**
     * 获取所有轮播图数据
     * 这里返回的数据跟dto一致，这里就懒得写了，直接复用
     */
    @GetMapping("/getLbtList")
    public Result<List<LbtDto>> getAllLbt() {
        List<LbtDto> list = settingService.getAllLbt();
        return Result.success(list);
    }

    /**
     * 获取所有公告信息
     */
    @GetMapping("/noticeList")
    public Result<List<Notice>> getNoticeList() {
        List<Notice> list = settingService.getAllNotice();
        return Result.success(list);
    }
    /**
     * 新增一条公告
     */
    @PostMapping("/addNotice")
    public Result addNotice(@RequestBody Notice notice) {
        settingService.addNotice(notice.getContent());
        return Result.accomplish();
    }
    /**
     * 删除一条公告
     */
    @DeleteMapping("/deleteNotice/{id}")
    public Result deleteNotice(@PathVariable Integer id){
        settingService.deleteNoticeById(id);
        return Result.accomplish();
    }

    /**
     * 查询演员推荐
     */
    @GetMapping("/actorList")
    public Result<List<MovieActor>> actorList() {
        List<MovieActor> actors = movieService.getAllActorData();
        return Result.success(actors);
    }

    /**
     * 删除一个演员数据
     */
    @DeleteMapping("/deleteActor/{id}")
    public Result deleteActor(@PathVariable Integer id){
        movieService.deleteActorById(id);
        return Result.accomplish();
    }
    /**
     * 添加一个演员
     */
    @GetMapping("/addActor")
    public Result addActor(@RequestParam String name){
        movieService.addActor(name);
        return Result.accomplish();
    }
}
