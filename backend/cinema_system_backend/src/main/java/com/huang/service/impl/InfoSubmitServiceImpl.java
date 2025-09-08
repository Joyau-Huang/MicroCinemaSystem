package com.huang.service.impl;

import com.huang.entity.dto.InfoCheckingDto;
import com.huang.entity.pojo.Employee;
import com.huang.entity.pojo.InfoSubmit;
import com.huang.entity.vo.CheckingInfoVo;
import com.huang.mapper.EmployeeMapper;
import com.huang.mapper.InfoSubmitMapper;
import com.huang.mapper.MovieHallMapper;
import com.huang.service.EmployeeService;
import com.huang.service.InfoSubmitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InfoSubmitServiceImpl implements InfoSubmitService {
    @Autowired
    private InfoSubmitMapper infoSubmitMapper;
    @Autowired
    private EmployeeMapper empMapper;
    @Autowired
    private MovieHallMapper hallMapper;

    /**
     * 新增一条待审核内容
     */
    @Override
    public void add(InfoSubmit obj) {
        LocalDateTime now = LocalDateTime.now();
        obj.setCreateTime(now);
        obj.setFinished(Byte.valueOf("0"));
        obj.setDelFlag(Byte.valueOf("0"));
        infoSubmitMapper.add(obj);
    }

    /**
     * 获取一个影厅管理员的全部提交记录,未被逻辑删除的
     */
    @Override
    public List<InfoSubmit> listByEmpId(Integer empId) {
        return infoSubmitMapper.getByEmpId(empId);
    }

    /**
     * 删除一条记录
     */
    @Override
    public void deleteById(Integer id) {
        infoSubmitMapper.deleteById(id);
    }

    /**
     * 查询全部未审核的数据
     */
    @Override
    public List<CheckingInfoVo> getAll() {
        List<CheckingInfoVo> coll =  infoSubmitMapper.getAll();
        for (CheckingInfoVo item : coll) {
            Integer emp = item.getEmpId();
            if(emp != null) {
                Employee employee = empMapper.getById(emp);
                item.setEmpName(employee.getName());
                Integer hall = employee.getMovieHall();
                String address = hallMapper.getAddressById(hall);
                item.setAddress(address);
            }
        }
        return coll;
    }

    /**
     * 通过一条审核记录
     */
    @Override
    public void approve(Integer id, Integer saId) {
        InfoSubmit info = new InfoSubmit();
        info.setId(id);
        info.setFinishId(saId);
        info.setFinished(Byte.valueOf("1"));
        info.setFinishTime(LocalDateTime.now());
        infoSubmitMapper.updateStatus(info);
    }

    /**
     * 驳回一条审核
     */
    @Override
    public void pass(InfoCheckingDto dto) {
        InfoSubmit info = new InfoSubmit();
        info.setId(dto.getId());
        info.setFinishId(dto.getSaId());
        info.setFinished(Byte.valueOf("2"));
        info.setFinishTime(LocalDateTime.now());
        info.setReason(dto.getReason());
        infoSubmitMapper.updateStatus(info);
    }
}
