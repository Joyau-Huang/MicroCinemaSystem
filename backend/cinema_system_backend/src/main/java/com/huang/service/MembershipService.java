package com.huang.service;

import com.huang.entity.pojo.MemberShip;
import com.huang.entity.pojo.UserMembership;
import com.huang.entity.vo.MemberShipVo;

import java.time.LocalDateTime;
import java.util.List;

public interface MembershipService {
    List<MemberShip> list();

    void update(MemberShip ms);

    void add(MemberShip ms);

    MemberShip getInfoById(Integer msId);
    String generatorNumberById(Integer msId, Integer userId);

    LocalDateTime getPastTimeByPeriod(Integer period);

    void setRelateWithUser(UserMembership ums);

    int countUserById(Integer id);

    void deleteById(Integer id);

    List<MemberShipVo> getAllByUserId(Integer id);
}
