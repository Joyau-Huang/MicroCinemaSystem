package com.huang.controller.admin;

import com.huang.entity.pojo.Snack;
import com.huang.entity.result.Result;
import com.huang.service.SnackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/admin/snack")
public class SnackController {
    @Autowired
    private SnackService snackService;
    @GetMapping
    public Result<List<Snack>> list() {
        List<Snack> snacks = snackService.list();
        return Result.success(snacks);
    }
    /**
     * 文件上传到snack/文件夹下
     */
    @PostMapping("/uploadPic")
    public Result<String> uploadPic(@RequestParam MultipartFile file) {
        String url = null;
        try {
            url = snackService.uploadPic(file);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return Result.success(url);
    }
    /**
     * 修改一条数据
     */
    @PostMapping("/update")
    public Result updateInfo(@RequestBody Snack snack) {
        snackService.update(snack);
        return Result.accomplish();
    }
    /**
     * 新增一条数据
     */
    @PostMapping("/add")
    public Result add(@RequestBody Snack snack) {
        snackService.add(snack);
        return Result.accomplish();
    }
    /**
     * 删除一条数据
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        snackService.delete(id);
        return Result.accomplish();
    }
}
