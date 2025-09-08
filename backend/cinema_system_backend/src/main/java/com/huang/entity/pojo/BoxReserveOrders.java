package com.huang.entity.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单表实体类（orders）
 */
public class BoxReserveOrders extends OrdersFather{
    private Integer id;
    private String ordersNumber;
    private Byte status;
    private Integer userId;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;
    private BigDecimal price;   // 这里表示总价，dto中是单价，是优惠后的总价
    private BigDecimal amount; // 总价，会员优惠前的总价
    private Integer movieHall;
    private Integer boxId;
    private Integer movieId;
    private String boxImg;
    private BigDecimal span;
    private String payId;
    private String ordersType;
    private String remark;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime; // dto中是毫秒值
    private String userName;
    private String userPhone;
    private String hallAddress;
    private String movieName;
    private String boxName;
    private Byte checking;  // 是否在审核中，0审核中，1通过，2驳回
    private String reason;  // 驳回原因
    private String payChannel;
    private LocalDateTime expireTime;   // 订单过期时间
    private Integer employeeId; // 服务人员id
    private Byte employeeRole;  // 服务人员角色
    private Byte finished;  // 订单是否已经完成


    public BoxReserveOrders() {
    }

    public BoxReserveOrders(Integer id, String ordersNumber, Byte status, Integer userId, LocalDateTime createTime, LocalDateTime payTime, BigDecimal price, BigDecimal amount, Integer movieHall, Integer boxId, Integer movieId, String boxImg, BigDecimal span, String payId, String ordersType, String remark, LocalDateTime startTime, String userName, String userPhone, String hallAddress, String movieName, String boxName, Byte checking, String reason, String payChannel, LocalDateTime expireTime, Integer employeeId, Byte employeeRole, Byte finished) {
        this.id = id;
        this.ordersNumber = ordersNumber;
        this.status = status;
        this.userId = userId;
        this.createTime = createTime;
        this.payTime = payTime;
        this.price = price;
        this.amount = amount;
        this.movieHall = movieHall;
        this.boxId = boxId;
        this.movieId = movieId;
        this.boxImg = boxImg;
        this.span = span;
        this.payId = payId;
        this.ordersType = ordersType;
        this.remark = remark;
        this.startTime = startTime;
        this.userName = userName;
        this.userPhone = userPhone;
        this.hallAddress = hallAddress;
        this.movieName = movieName;
        this.boxName = boxName;
        this.checking = checking;
        this.reason = reason;
        this.payChannel = payChannel;
        this.expireTime = expireTime;
        this.employeeId = employeeId;
        this.employeeRole = employeeRole;
        this.finished = finished;
    }

    /**
     * 获取
     * @return id
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取
     * @return ordersNumber
     */
    public String getOrdersNumber() {
        return ordersNumber;
    }

    /**
     * 设置
     * @param ordersNumber
     */
    public void setOrdersNumber(String ordersNumber) {
        this.ordersNumber = ordersNumber;
    }

    /**
     * 获取
     * @return status
     */
    public Byte getStatus() {
        return status;
    }

    /**
     * 设置
     * @param status
     */
    public void setStatus(Byte status) {
        this.status = status;
    }

    /**
     * 获取
     * @return userId
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * 设置
     * @param userId
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    /**
     * 获取
     * @return createTime
     */
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    /**
     * 设置
     * @param createTime
     */
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取
     * @return payTime
     */
    public LocalDateTime getPayTime() {
        return payTime;
    }

    /**
     * 设置
     * @param payTime
     */
    public void setPayTime(LocalDateTime payTime) {
        this.payTime = payTime;
    }

    /**
     * 获取
     * @return price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * 设置
     * @param price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * 获取
     * @return amount
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * 设置
     * @param amount
     */
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    /**
     * 获取
     * @return movieHall
     */
    public Integer getMovieHall() {
        return movieHall;
    }

    /**
     * 设置
     * @param movieHall
     */
    public void setMovieHall(Integer movieHall) {
        this.movieHall = movieHall;
    }

    /**
     * 获取
     * @return boxId
     */
    public Integer getBoxId() {
        return boxId;
    }

    /**
     * 设置
     * @param boxId
     */
    public void setBoxId(Integer boxId) {
        this.boxId = boxId;
    }

    /**
     * 获取
     * @return movieId
     */
    public Integer getMovieId() {
        return movieId;
    }

    /**
     * 设置
     * @param movieId
     */
    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }

    /**
     * 获取
     * @return boxImg
     */
    public String getBoxImg() {
        return boxImg;
    }

    /**
     * 设置
     * @param boxImg
     */
    public void setBoxImg(String boxImg) {
        this.boxImg = boxImg;
    }

    /**
     * 获取
     * @return span
     */
    public BigDecimal getSpan() {
        return span;
    }

    /**
     * 设置
     * @param span
     */
    public void setSpan(BigDecimal span) {
        this.span = span;
    }

    /**
     * 获取
     * @return payId
     */
    public String getPayId() {
        return payId;
    }

    /**
     * 设置
     * @param payId
     */
    public void setPayId(String payId) {
        this.payId = payId;
    }

    /**
     * 获取
     * @return ordersType
     */
    public String getOrdersType() {
        return ordersType;
    }

    /**
     * 设置
     * @param ordersType
     */
    public void setOrdersType(String ordersType) {
        this.ordersType = ordersType;
    }

    /**
     * 获取
     * @return remark
     */
    public String getRemark() {
        return remark;
    }

    /**
     * 设置
     * @param remark
     */
    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * 获取
     * @return startTime
     */
    public LocalDateTime getStartTime() {
        return startTime;
    }

    /**
     * 设置
     * @param startTime
     */
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    /**
     * 获取
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * 设置
     * @param userName
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * 获取
     * @return userPhone
     */
    public String getUserPhone() {
        return userPhone;
    }

    /**
     * 设置
     * @param userPhone
     */
    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone;
    }

    /**
     * 获取
     * @return hallAddress
     */
    public String getHallAddress() {
        return hallAddress;
    }

    /**
     * 设置
     * @param hallAddress
     */
    public void setHallAddress(String hallAddress) {
        this.hallAddress = hallAddress;
    }

    /**
     * 获取
     * @return movieName
     */
    public String getMovieName() {
        return movieName;
    }

    /**
     * 设置
     * @param movieName
     */
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    /**
     * 获取
     * @return boxName
     */
    public String getBoxName() {
        return boxName;
    }

    /**
     * 设置
     * @param boxName
     */
    public void setBoxName(String boxName) {
        this.boxName = boxName;
    }

    /**
     * 获取
     * @return checking
     */
    public Byte getChecking() {
        return checking;
    }

    /**
     * 设置
     * @param checking
     */
    public void setChecking(Byte checking) {
        this.checking = checking;
    }

    /**
     * 获取
     * @return reason
     */
    public String getReason() {
        return reason;
    }

    /**
     * 设置
     * @param reason
     */
    public void setReason(String reason) {
        this.reason = reason;
    }

    /**
     * 获取
     * @return payChannel
     */
    public String getPayChannel() {
        return payChannel;
    }

    /**
     * 设置
     * @param payChannel
     */
    public void setPayChannel(String payChannel) {
        this.payChannel = payChannel;
    }

    /**
     * 获取
     * @return expireTime
     */
    public LocalDateTime getExpireTime() {
        return expireTime;
    }

    /**
     * 设置
     * @param expireTime
     */
    public void setExpireTime(LocalDateTime expireTime) {
        this.expireTime = expireTime;
    }

    /**
     * 获取
     * @return employeeId
     */
    public Integer getEmployeeId() {
        return employeeId;
    }

    /**
     * 设置
     * @param employeeId
     */
    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * 获取
     * @return employeeRole
     */
    public Byte getEmployeeRole() {
        return employeeRole;
    }

    /**
     * 设置
     * @param employeeRole
     */
    public void setEmployeeRole(Byte employeeRole) {
        this.employeeRole = employeeRole;
    }

    /**
     * 获取
     * @return finished
     */
    public Byte getFinished() {
        return finished;
    }

    /**
     * 设置
     * @param finished
     */
    public void setFinished(Byte finished) {
        this.finished = finished;
    }

    public String toString() {
        return "BoxReserveOrders{id = " + id + ", ordersNumber = " + ordersNumber + ", status = " + status + ", userId = " + userId + ", createTime = " + createTime + ", payTime = " + payTime + ", price = " + price + ", amount = " + amount + ", movieHall = " + movieHall + ", boxId = " + boxId + ", movieId = " + movieId + ", boxImg = " + boxImg + ", span = " + span + ", payId = " + payId + ", ordersType = " + ordersType + ", remark = " + remark + ", startTime = " + startTime + ", userName = " + userName + ", userPhone = " + userPhone + ", hallAddress = " + hallAddress + ", movieName = " + movieName + ", boxName = " + boxName + ", checking = " + checking + ", reason = " + reason + ", payChannel = " + payChannel + ", expireTime = " + expireTime + ", employeeId = " + employeeId + ", employeeRole = " + employeeRole + ", finished = " + finished + "}";
    }
}
