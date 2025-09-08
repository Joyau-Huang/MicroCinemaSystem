package com.huang.task;

import com.huang.constant.OrdersTypeConstants;
import com.huang.entity.dto.DeleteOrdersDto;
import com.huang.entity.vo.ExpireOrdersVo;
import com.huang.mapper.OrdersMapper;
import com.huang.service.OrdersService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单超时取消定时任务
 */
@Component
@Slf4j
public class OrderAutoCancelTask {
    @Resource
    private OrdersMapper ordersMapper;
    @Resource
    private OrdersService ordersService;
    @Scheduled(cron = "0 * * * * ?")  // 每分钟扫描一次
    public void autoScanAndCancelOrders() {
        log.warn("定时任务， 处理超时订单 -> {}", LocalDateTime.now());
        List<ExpireOrdersVo> boxList =  ordersMapper.selectAllBoxOrders();  // 查询全部包厢订单（待付款的）
        if(boxList != null && boxList.size() > 0) {
            for (ExpireOrdersVo boxOrder : boxList) {
                if(boxOrder.getExpireTime() == null) {  // 包厢订单还没有审核，没有设置过期时间
                    continue;
                }
                LocalDateTime now = LocalDateTime.now();
                if(boxOrder.getExpireTime().isBefore(now)) {  // 如果已经过期了，就取消该订单，这里的业务取消订单就是删除订单
                    ordersMapper.deleteBoxOrderById(boxOrder.getId());
                }
            }
        }
        // 处理会员订单
        List<ExpireOrdersVo>  msList = ordersMapper.selectAllMsOrders();
        if(msList != null && msList.size() > 0) {
            for (ExpireOrdersVo msOrder : msList) {
                LocalDateTime now = LocalDateTime.now();
                if(msOrder.getExpireTime().isBefore(now)) {
                    ordersMapper.deleteMembershipOrdersById(msOrder.getId());
                }
            }
        }
        // 处理零食订单
        List<ExpireOrdersVo> snacks = ordersMapper.selectAllSnackOrders();
        if(snacks != null && snacks.size() > 0) {
            for (ExpireOrdersVo snack : snacks) {
                LocalDateTime now = LocalDateTime.now();
                if(snack.getExpireTime().isBefore(now)) {
                    DeleteOrdersDto dto = new DeleteOrdersDto(snack.getId(), OrdersTypeConstants.snackOrderType);
                    ordersService.cancelByIdAndType(dto);  // 删除零食订单要删除明细数据，故不直接使用mapper进行删除
                }
            }
        }
    }
}
