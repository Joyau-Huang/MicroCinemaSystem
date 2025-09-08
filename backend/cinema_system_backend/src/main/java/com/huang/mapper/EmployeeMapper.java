package com.huang.mapper;

import com.huang.entity.dto.AddEmployeeDto;
import com.huang.entity.dto.EmpQueryDto;
import com.huang.entity.dto.LoginAdmin;
import com.huang.entity.dto.UpdateAdminInfoDto;
import com.huang.entity.pojo.EmpIdAndRole;
import com.huang.entity.pojo.Employee;
import com.huang.entity.vo.EmployeeVo;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 员工相关
 */
@Mapper
public interface EmployeeMapper {
    /**
     * 根据员工的工号查询一个具体的员工,只查询id和password和role
     */
    @Select("select id,password,role from employee where job_number = #{account} and role = #{role}")
    Employee getEmpByJobNumber(LoginAdmin emp);

    /**
     * 根据id获取员工信息
     */
    @Select("select * from employee where id = #{id}")
    Employee getById(Integer id);

    /**
     * 条件查询
     */
    List<EmployeeVo> queryByCondition(EmpQueryDto dto);

    /**
     * 根据id删除数据
     */
    @Delete("delete from employee where id = #{id}")
    void deleteById(Integer id);

    /**
     * 将id对应的员工的角色设为2（影厅管理员）
     */
    @Update("update employee set role = 2 where id = #{employeeId}")
    void updateRoleById(Integer employeeId);

    /**
     * 将id对应的员工的角色设为3（普通员工）
     */
    @Update("update employee set role = 3 where id = #{adminId}")
    void modifyRoleById(Integer adminId);

    /**
     * 修改头像和联系方式
     */
    @Update("update employee set avatar = #{avatar}, phone = #{phone} where id = #{id}")
    void updateAvatarAndPhone(UpdateAdminInfoDto dto);

    /**
     * 查询一个影厅影厅所有未请假的员工
     */
    @Select("select id, role from employee where movie_hall = #{mhId} and status = 1")
    List<EmpIdAndRole> selectAllNormalEmpByMovieHall(Integer mhId);

    /**
     * 修改员工基本信息
     */
    @Update("update employee set name = #{name}, age = #{age}, email = #{email}, phone = #{phone} where id = #{id}")
    void updateBaseInfo(Employee emp);

    @Update("update employee set status = #{status} where id = #{id}")
    void updateStatusById(@Param("id") Integer id, @Param("status") Byte status);

    /**
     * 统计属于某个影厅的管理员的个数
     */
    @Select("select count(*) from employee where movie_hall = #{id} and role = 2")
    Integer countAdminByMhId(Integer id);

    /**
     * 新增员工
     * 返回自增主键
     */
    void add(Employee emp);

    /**
     *获取某个影厅当前的正常的员工数量
     */
    @Select("select count(*) from employee where movie_hall = #{movieHall} and status = 1")
    Integer getNormalEmpCountById(Integer movieHall);
}
