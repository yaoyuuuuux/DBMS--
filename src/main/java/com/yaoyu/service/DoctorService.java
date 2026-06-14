package com.yaoyu.service;

import com.yaoyu.entity.Doctor;
import com.yaoyu.entity.DoctorStats;

import java.util.List;

/**
 * 医生业务逻辑接口
 */
public interface DoctorService {

    // 查询所有医生（患者浏览医生列表）
    List<Doctor> findAll();

    // 根据科室ID查询医生
    List<Doctor> findByDeptId(Integer deptId);

    // 根据ID查询单个医生
    Doctor findById(Integer doctorId);

    // 新增医生（管理员功能）
    void insert(Doctor doctor);

    // 更新医生信息（管理员功能）
    void updateById(Doctor doctor);

    // 删除医生（触发器会阻止有未完成预约的删除）
    void deleteById(Integer doctorId);

    // 【视图】查询所有医生统计信息
    List<DoctorStats> findAllStats();
}
