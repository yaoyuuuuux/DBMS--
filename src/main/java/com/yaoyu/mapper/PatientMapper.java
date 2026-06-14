package com.yaoyu.mapper;

import com.yaoyu.entity.Patient;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PatientMapper {
    // 根据 userId 查询患者信息
    Patient findByUserId(Integer userId);
    
    // 插入患者记录
    int insert(Patient patient);
}