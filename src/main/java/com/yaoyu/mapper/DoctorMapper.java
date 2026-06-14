package com.yaoyu.mapper;

import com.yaoyu.entity.Doctor;
import com.yaoyu.entity.DoctorStats;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 医生相关的数据库操作接口
 */
@Mapper
public interface DoctorMapper {

    // 查询所有医生（患者浏览医生列表）
    List<Doctor> findAll();

    // 根据科室ID查询医生（按科室筛选）
    List<Doctor> findByDeptId(Integer deptId);

    // 根据ID查询单个医生
    Doctor findById(Integer doctorId);

    // 根据 user_id 查询医生
    Doctor findByUserId(Integer userId);

    // 新增医生
    void insert(Doctor doctor);

    // 更新医生信息
    void updateById(Doctor doctor);

    // 删除医生（触发器 prevent_doctor_deletion 会在有未完成预约时阻止删除）
    void deleteById(Integer doctorId);

    // 根据 user_id 删除医生记录
    void deleteByUserId(Integer userId);

    // 【视图查询】查询 vw_doctor_stats 视图（医生统计信息）
    List<DoctorStats> findAllStats();
}
