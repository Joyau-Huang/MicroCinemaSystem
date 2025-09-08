package com.huang.mapper;

import com.huang.entity.dto.LogFilterParamsDto;
import com.huang.entity.pojo.AdminLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 管理端记录日志操作
 */
@Mapper
public interface AdminLogMapper {
    /**
     * 新增日志
     */
    @Insert("insert into mylogs values(null, #{module}, #{userId}, #{userRole}, #{name}, now(), #{remark}, #{type})")
    void insert(AdminLog logs);

    /**
     * 条件查询
     */
    List<AdminLog> list(LogFilterParamsDto dto);

    /**
     * 批量删除
     */
    void batchDelete(List<Integer> ids);
}
