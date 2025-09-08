package com.huang.mapper;

import com.huang.entity.pojo.InfoSubmit;
import com.huang.entity.result.Result;
import com.huang.entity.vo.CheckingInfoVo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;


@Mapper
public interface InfoSubmitMapper {
    /**
     * 新增
     * 数据库中审核状态加了默认值0
     */
    @Insert("insert into commoncheck values(null,#{empId}, #{content}, #{finished}, #{createTime}, null,null, #{delFlag}, #{remark}, #{reason})")
    void add(InfoSubmit obj);

    /**
     * 获取一个影厅管理员的全部提交记录,未被逻辑删除的
     */
    @Select("select * from commoncheck where emp_id = #{empId} and del_flag = 0 order by create_time desc")
    List<InfoSubmit> getByEmpId(Integer empId);

    /**
     * 删除一条记录
     */
    @Update("update commoncheck set del_flag = 1 where id = #{id}")
    void deleteById(Integer id);

    /**
     * 查询全部未审核的数据
     */
    @Select("select * from commoncheck where finished = 0")
    List<CheckingInfoVo> getAll();

    /**
     * 改变审核的状态信息，包括时间等字段
     */
    @Update("update commoncheck set finished = #{finished}, finish_time = #{finishTime}, finish_id = #{finishId}, reason = #{reason} where id = #{id}")
    void updateStatus(InfoSubmit info);
}
