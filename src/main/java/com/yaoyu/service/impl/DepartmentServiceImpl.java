package com.yaoyu.service.impl;

import com.yaoyu.entity.Department;
import com.yaoyu.mapper.DepartmentMapper;
import com.yaoyu.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public List<Department> findAll() {
        return departmentMapper.findAll();
    }

    @Override
    public Department findById(Integer deptId) {
        return departmentMapper.findById(deptId);
    }

    @Override
    public void insert(Department department) {
        departmentMapper.insert(department);
    }

    @Override
    public void updateById(Department department) {
        departmentMapper.updateById(department);
    }

    @Override
    public void deleteById(Integer deptId) {
        departmentMapper.deleteById(deptId);
    }
}
