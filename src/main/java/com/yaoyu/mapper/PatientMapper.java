package com.yaoyu.mapper;

import com.yaoyu.entity.Patient;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PatientMapper {
    // 根据 userId 查询患者信息
    Patient findByUserId(Integer userId);
    
    // 插入患者记录
    int insert(Patient patient);
    
    // 根据 user_id 删除患者记录
    void deleteByUserId(Integer userId);
    
    // 清除对指定医生的引用（将 doctor_id 设为 NULL）
    // doctorId: 医生的 doctor_id（不是 user_id）
    void clearDoctorId(Integer doctorId);
}