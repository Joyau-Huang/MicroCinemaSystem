package com.huang.task;

import com.huang.mapper.MembershipMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 定时清理过期会员
 * -- 每天凌晨，清除一下数据库中（用户-会员）表中已经过期的数据
 */
@Component
@Slf4j
public class AutoClearTimeoutMs {
    @Resource
    private MembershipMapper msMapper;
    @Scheduled(cron = "0 0 0 * * ?")
    public void clearTimeoutMs() {
        log.warn("开始执行定时任务，自动清理已过期的会员数据");
        try{
            LocalDateTime now = LocalDateTime.now();
            msMapper.deleteRelateByTime(now);  // 删除过期时间小于当前时间的数据
        }catch (Exception e) {
            log.warn("定时任务，处理过期会员信息出现异常");
        }
    }
}
