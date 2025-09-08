package com.huang.service.impl;

import cn.hutool.core.util.RandomUtil;
import com.huang.constant.ErrorMessage;
import com.huang.entity.pojo.MemberShip;
import com.huang.entity.pojo.User;
import com.huang.entity.pojo.UserMembership;
import com.huang.entity.vo.MemberShipVo;
import com.huang.exception.UserNotBindingPhoneException;
import com.huang.mapper.MembershipMapper;
import com.huang.mapper.UserMapper;
import com.huang.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MembershipServiceImpl implements MembershipService {
    @Autowired
    private MembershipMapper membershipMapper;
    @Autowired
    private UserMapper userMapper;

    /**
     * 获取全部会员数据
     */
    @Override
    public List<MemberShip> list() {
        return membershipMapper.list();
    }

    /**
     * 修改一条数据
     */
    @Override
    public void update(MemberShip ms) {
        membershipMapper.update(ms);
    }

    /**
     * 新增一条数据
     */
    @Override
    public void add(MemberShip ms) {
        membershipMapper.add(ms);
    }

    /**
     * 根据id获取
     */
    @Override
    public MemberShip getInfoById(Integer msId) {
        return membershipMapper.getById(msId);
    }

    /**
     * 根据会员id生成会员号
     */
    @Override
    public String generatorNumberById(Integer msId, Integer userId){
        // 直接采用前缀（前四位）加手机号
        User user = userMapper.getById(userId);
        String phone = user.getPhone();
        if(phone == null) {
            throw new UserNotBindingPhoneException(ErrorMessage.userNotBindingPhone);
        }
        MemberShip ms = membershipMapper.getById(msId);
        String prefix = ms.getPrefix();
        StringBuilder sb = new StringBuilder();
        sb.append(prefix).append(phone);
        return sb.toString();
    }

    /**
     * 根据周期计算过期时间
     */
    @Override
    public LocalDateTime getPastTimeByPeriod(Integer period) {
        LocalDateTime now = LocalDateTime.now();
        return now.plusDays(period);
    }

    /**
     * 设置用户与会员的联系
     */
    @Override
    public void setRelateWithUser(UserMembership ums) {
        membershipMapper.insertUms(ums);
    }

    /**
     * 查询某种会员类型当前的使用人数
     */
    @Override
    public int countUserById(Integer id) {
        LocalDateTime now = LocalDateTime.now();
        return membershipMapper.countUserById(id, now);
    }

    /**
     * 根据id删除
     */
    @Override
    public void deleteById(Integer id) {
        membershipMapper.deleteById(id);
    }

    /**
     * 获取一个用户的所有未过期的会员
     */
    @Override
    public List<MemberShipVo> getAllByUserId(Integer id) {
        return membershipMapper.getAllByUserId(id);
    }

}
