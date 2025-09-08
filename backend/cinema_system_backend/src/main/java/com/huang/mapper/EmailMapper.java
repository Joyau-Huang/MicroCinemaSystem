package com.huang.mapper;

import com.huang.entity.pojo.Email;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EmailMapper {
    void add(Email email);
}
