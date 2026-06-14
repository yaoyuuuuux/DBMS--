package com.yaoyu.mapper;

import com.yaoyu.entity.Department;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 科室相关的数据库操作接口
 */
@Mapper
public interface DepartmentMapper {

    // 查询所有科室
    List<Department> findAll();

    // 根据ID查询单个科室
    Department findById(Integer deptId);

    // 新增科室
    void insert(Department department);

    // 更新科室名称
    void updateById(Department department);

    // 删除科室
    void deleteById(Integer deptId);
}
