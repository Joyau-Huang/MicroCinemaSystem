package com.huang.mapper;

import com.huang.entity.dto.RejectOrderDto;
import com.huang.entity.pojo.*;
import com.huang.entity.result.Result;
import com.huang.entity.vo.*;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface OrdersMapper {
    /**
     * 获取一个用户的所有会员订单
     */

    List<BaseOrdersVo> getMembershipOrdersByUserId(Integer id);

    /**
     * 向会员订单表插入一条数据
     */
    void insertToMembership(MembershipOrders mo);


    /**
     * 新增一条包厢订单
     */
    void insertToBoxOrder(BoxReserveOrders bro);

    /**
     * 获取一个用户的所有包厢订单
     */
    List<BaseOrdersVo> getBoxOrdersByUserId(Integer id);

    /**
     * 获取一个用户的所有零食订单
     */
    List<BaseOrdersVo> getSnackOrdersByUserId(Integer id);

    /**
     * 下面三个方法分别查询三种订单的基础信息
     */
    MyOrders selectByMembershipOrderNumber(String ordersNumber);

    MyOrders selectByBoxOrderNumber(String ordersNumber);
    @Select("select * from snacks_orders where orders_number = #{ordersNumber}")
    MyOrders selectBySnackOrderNumber(String ordersNumber);

    /**
     * 根据会员订单号查询会员订单id
     */
    @Select("select id from membership_orders where orders_number = #{outTradeNo}")
    Integer getMSOrderIdByOrdersNumber(String outTradeNo);

    /**
     * 根据包厢订单号查询包厢订单id
     */
    @Select("select id from orders where orders_number = #{outTradeNo}")
    Integer getBoxOrderIdByOrdersNumber(String outTradeNo);

    /**
     * 根据包厢订单号查询包厢订单id
     */
    @Select("select id from snacks_orders where orders_number = #{outTradeNo}")
    Integer getSnackOrdersByNumber(String outTradeNo);

    /**
     * 根据订单id查询订单， 包厢订单表
     */
    @Select("select * from orders where id = #{ordersId}")
    BoxReserveOrders queryBoxOrdersById(Integer ordersId);

    /**
     * 根据订单id查询订单， 会员订单表
     */
    @Select("select * from membership_orders where id = #{ordersId}")
    MembershipOrders queryMsOrdersById(Integer ordersId);

    /**
     * 更新包厢订单的信息
     */
    @Update("update orders set pay_channel = #{payChannel}, status = #{status}, pay_id = #{payId}, pay_time = #{payTime} where id = #{id}")
    void updateBro(BoxReserveOrders bro);

    /**
     * 更新会员订单的信息
     */
    @Update("update membership_orders set finished = #{finished},pay_channel = #{payChannel}, status = #{status}, pay_id = #{payId}, pay_time = #{payTime} where id = #{id}")
    void updateMso(MembershipOrders mso);

    /**
     * 更新零食订单表的信息
     */
    @Update("update snacks_orders set status = #{status}, pay_time = #{payTime}, pay_id = #{payId}, pay_channel = #{payChannel} where id = #{id}")
    void updateSo(SnackOrder so);

    /**
     * 新增零食订单，返回自增主键
     */
    void insertSnackOrders(SnackOrder so);

    /**
     * 向零食订单明细表插入一条数据
     */
    @Insert("insert into snacks_orders_detail values (null, #{name}, #{pic}, #{orderId}, #{snackId}, #{number}, #{smallTotal}, #{price})")
    void insertSnackToSnackDetail(SnackOrdersDetail sod);

    /**
     * 根据零食订单id获取该条订单的全部信息
     */
    @Select("select * from snacks_orders where id = #{ordersId}")
    SnackOrder querySnackOrdersById(Integer ordersId);

    /**
     * 根据id删除包厢订单
     */
    @Delete("delete from orders where id = #{id}")
    void deleteBoxOrderById(Integer id);

    /**
     * 根据id删除会员订单数据
     */
    @Delete("delete from membership_orders where id = #{id}")
    void deleteMembershipOrdersById(Integer id);

    /**
     * 删除订单明细表中订单id为参数的数据
     */
    @Delete("delete from snacks_orders_detail where order_id = #{id}")
    void deleteOrderDetailBySnackOrderId(Integer id);

    @Delete("delete from snacks_orders where id = #{id}")
    void deleteSnackOrderById(Integer id);

    List<BaseOrdersVo> queryBoxOrdersByFilter(@Param("ordersNumber") String ordersNumber, @Param("status") Byte status, @Param("finished") Byte finished, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    List<BaseOrdersVo> queryMsOrdersByFilter(@Param("ordersNumber") String ordersNumber,@Param("status") Byte status, @Param("finished") Byte finished, @Param("startTime") LocalDateTime startTime,  @Param("endTime") LocalDateTime endTime);

    List<BaseOrdersVo> querySnackOrdersByFilter(@Param("ordersNumber") String ordersNumber,@Param("status") Byte status, @Param("finished") Byte finished, @Param("startTime") LocalDateTime startTime,  @Param("endTime") LocalDateTime endTime);

    /**
     * 根据零食订单的订单id获取下单用户的id
     */
    @Select("select user_id from snacks_orders where id = #{orderId}")
    Integer getUserIdBySnackOrderId(Integer orderId);

    /**
     * 根据零食订单id，查询明细
     */
    List<SnackVo> querySnackDetailByOrderId(Integer orderId);

    /**
     * 查询一个包厢今天的所有已接单
     */
    @Select("select * from orders where box_id = #{boxId} and checking = 1 and start_time >= #{startToday} and start_time < #{endToday}")
    List<ReceiveOrderVo> selectByBoxIdAndChecking(@Param("boxId") Integer boxId, @Param("startToday") LocalDateTime startToday, @Param("endToday") LocalDateTime endToday);

    /**
     *  获取一个影厅的所有未接单，排除已拒单
     */
    @Select("select * from orders where movie_hall = #{id} and checking = 0")
    List<ReceiveOrderVo> getAllIngOrderByHall(Integer id);

    /**
     * 更新checking状态为1,分配员工
     */
    @Update("update orders set checking = 1, expire_time = #{expireTime}, employee_id = #{targetEmpId}, employee_role = #{role} where id = #{id}")
    void updateOrderCheckingById(@Param("id") Integer id, @Param("expireTime") LocalDateTime expireTime, @Param("targetEmpId") Integer targetEmpId,@Param("role") Byte role);

    /**
     * 拒单
     */
    @Update("update orders set checking = 2, reason = #{reason} where id = #{id}")
    void receiveOrderById(RejectOrderDto dto);

    /**
     * 查询全部包厢订单（待付款的）
     */
    @Select("select id, expire_time from orders where status = 0")
    List<ExpireOrdersVo> selectAllBoxOrders();

    /**
     * 查询所有会员订单（待付款的）
     */
    @Select("select id, expire_time from membership_orders where status = 0")
    List<ExpireOrdersVo> selectAllMsOrders();

    /**
     * 查询所有零食订单（待付款的）
     */
    @Select("select id, expire_time from snacks_orders where status = 0")
    List<ExpireOrdersVo> selectAllSnackOrders();

    /**
     * 根据订单id查询该订单所属的影厅id
     */
    @Select("select movie_hall from orders where id = #{id}")
    Integer getMovieHallIdByBoxOrderId(Integer id);

    /**
     * 今日包厢订单营收
     */
    @Select("select sum(price) from orders where status = 1 and pay_time >= #{startTime} and pay_time <= #{endTime}")
    BigDecimal calcTodayBoxIncome(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 今日零食订单营收
     */
    @Select("select sum(price) from snacks_orders where status = 1 and pay_time >= #{startTime} and pay_time <= #{endTime}")
    BigDecimal calcTodaySnackIncome(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 今日会员订单营收
     */
    @Select("select sum(price) from membership_orders where status = 1 and pay_time >= #{startTime} and pay_time <= #{endTime}")
    BigDecimal calcTodayMsIncome(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 今日已付款包厢订单数量
     */
    @Select("select count(*) from orders where status = 1 and pay_time >= #{startTime} and pay_time <= #{endTime}")
    Integer getTodayAllBoxOrdersNumber(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 今日已付款零食订单数量
     */
    @Select("select count(*) from snacks_orders where status = 1 and pay_time >= #{startTime} and pay_time <= #{endTime}")
    Integer getTodayAllSnackOrdersNumber(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 今日已付款会员订单数量
     */
    @Select("select count(*) from membership_orders where status = 1 and pay_time >= #{startTime} and pay_time <= #{endTime}")
    Integer getTodayAllMsOrdersNumber(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);


    /**
     * 当前待接单
     */
    @Select("select count(*) from orders where checking = 0")
    Integer selectAllNotReceiveOrders();

    /**
     * 开始时间在进入的订单数量
     */
    @Select("select count(*) from orders where start_time >= #{startTime} and start_time <= #{endTime}")
    Integer selectToayAllReceiveOrders(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 根据零食订单号查询该订单包含的所有零食的id，以及该单下单的数量
     */
    List<SnackSaleCountVo> selectSnackIdAndCountByOrderId(Integer orderId);

    /**
     * 统计今日拒单量
     * 由于数据库中没有维护接单或拒单的时间，这里粗略的认为下单时间就是接单或拒单时间
     */
    @Select("select count(*) from orders where checking = 2 and create_time >= #{startTime} and create_time <= #{endTime}")
    Integer countTodayRejectOrder(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 根据服务人员id和角色查询订单列表
     * 只查询已支付未完成的订单
     */
    @Select("select * from orders where employee_id = #{id} and employee_role = #{role} and finished = 0 and status = 1")
    List<BoxReserveOrders> getAllBoxOrderByEmp(@Param("id") Integer id, @Param("role") Byte role);

    /**
     * 查询一个用户的所有已支付，未完成的零食订单
     */
    @Select("select * from snacks_orders where user_id = #{userId} and finished = 0 and status = 1")
    List<SnackOrder> getAllSnackOrderByUser(Integer userId);


    /**
     * 根据零食订单的id获取这个订单的零食明细数据
     */
    @Select("select * from snacks_orders_detail where order_id = #{orderId}")
    List<SnackOrdersDetail> getDetailBySnackOrderId(Integer orderId);

    /**
     * 设置一个零食订单为已完成
     */
    @Update("update snacks_orders set finished = 1 where id = #{orderId}")
    void updateSnackFinishedById(Integer orderId);

    /**
     * 设置一个包厢订单为已完成
     */
    @Update("update orders set finished = 1 where id = #{orderId}")
    void updateBoxFinishedById(Integer orderId);

    /**
     * 查询某个用户对某部电影的观影次数
     */
    @Select("select count(*) from orders where finished = 1 and user_id = #{userId} and movie_id = #{movieId}")
    Integer getLookMovieCount(Integer userId, Integer movieId);

    /**
     * 根据包厢订单id获取这个订单对应的用户id
     */
    @Select("select user_id from orders where id = #{id}")
    Integer getUserIdByBoxOrderId(Integer id);
}
