package com.yaoyu.entity;


import lombok.Data;

/**
 * 医生实体类
 * 对应数据库 doctors 表
 */
@Data
public class Doctor {
    private Integer doctorId;       // 主键
    private Integer userId;         // 关联 users 表
    private Integer deptId;         // 关联 departments 表
    private String doctorName;      // 医生姓名（doctors 表自己的字段）
    private String title;           // 职称
    private Integer maxPatients;    // 每日最大接诊量
    private String specialty;       // 专长
}

