package com.huang.controller.admin;

import com.huang.annotation.AutoLog;
import com.huang.entity.dto.InfoCheckingDto;
import com.huang.entity.pojo.InfoSubmit;
import com.huang.entity.result.Result;
import com.huang.entity.vo.CheckingInfoVo;
import com.huang.enumeration.OperationType;
import com.huang.service.InfoSubmitService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/infoSubmit")
@Slf4j
public class InfoSubmitController {
    @Autowired
    private InfoSubmitService infoSubmitService;
    @AutoLog(value = OperationType.insert, operationModule = "信息提交模块", description = "发起一条待审核消息")
    @PostMapping("/add")
    public Result add(@RequestBody InfoSubmit obj) {
        infoSubmitService.add(obj);
        return Result.accomplish();
    }

    /**
     * 获取一个影厅管理员的全部提交记录,未被逻辑删除的
     */
    @GetMapping("/list")
    public Result<List<InfoSubmit>> list(@RequestParam Integer empId){
        List<InfoSubmit> list = infoSubmitService.listByEmpId(empId);
        return Result.success(list);
    }

    /**
     * 逻辑删除一条提交记录
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        infoSubmitService.deleteById(id);
        return Result.accomplish();
    }

    /**
     * 查询全部未审核的数据
     */
    @GetMapping("/all")
    public Result<List<CheckingInfoVo>> getAll() {
        List<CheckingInfoVo> list = infoSubmitService.getAll();
        return Result.success(list);
    }

    /**
     * 通过一条审核记录
     */
    @PostMapping("/approve")
    public Result approve(@RequestBody InfoCheckingDto dto){
        infoSubmitService.approve(dto.getId(), dto.getSaId());
        return Result.accomplish();
    }

    /**
     * 驳回一条审核记录
     */
    @PostMapping("/pass")
    public Result pass(@RequestBody InfoCheckingDto dto){
        log.warn("驳回 -> {}", dto);
        infoSubmitService.pass(dto);
        return Result.accomplish();
    }
}
