package com.yaoyu.service;

import com.yaoyu.entity.Department;

import java.util.List;

/**
 * 科室业务逻辑接口
 */
public interface DepartmentService {

    // 查询所有科室
    List<Department> findAll();

    // 根据ID查询单个科室
    Department findById(Integer deptId);

    // 新增科室
    void insert(Department department);

    // 更新科室
    void updateById(Department department);

    // 删除科室
    void deleteById(Integer deptId);
}
