package com.huang.controller.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.huang.entity.dto.LogFilterParamsDto;
import com.huang.entity.pojo.AdminLog;
import com.huang.entity.result.PageResult;
import com.huang.entity.result.Result;
import com.huang.mapper.AdminLogMapper;
import com.huang.utils.DateUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/admin/log")
public class LogController {
    @Resource
    private AdminLogMapper logMapper;
    @PostMapping("/filterQuery")
    public Result<PageResult<List<AdminLog>>> list(@RequestBody LogFilterParamsDto dto) {
        log.warn("接收到请求参数 -> {}" , dto);
        String[] dateRange = dto.getDateRange();
        LocalDateTime startTime = null;
        LocalDateTime endTime = null;
        // 如果前端传递了这个参数才进行处理
        if(dateRange != null && dateRange.length > 0) {
            startTime = DateUtil.convertMillisToEastEightZone(dateRange[0]);
            endTime = DateUtil.convertMillisToEastEightZone(dateRange[1]);
        }
        dto.setStartTime(startTime);
        dto.setEndTime(endTime);
        PageHelper.startPage(dto.getCurrentPage(), dto.getPageSize());
        List<AdminLog> list = logMapper.list(dto);
        PageInfo<AdminLog> pageInfo = new PageInfo<>(list);
        PageResult<List<AdminLog>> pr = new PageResult<>(pageInfo.getTotal(), pageInfo.getList());
        return Result.success(pr);
    }

    @DeleteMapping("/batchDeleteService/{ids}")
    public Result batchDelete(@PathVariable List<Integer> ids){
        logMapper.batchDelete(ids);
        return Result.accomplish();
    }
}
