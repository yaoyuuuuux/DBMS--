package com.yaoyu.entity;

import lombok.Data;

/**
 * 患者实体类
 * 对应数据库 patients 表
 */
@Data
public class Patient {
    // 主键
    private Integer patientId;

    // 关联 users 表
    private Integer userId;

    // 患者姓名（注意：数据库字段是 patient_name，不是 name）
    private String patientName;

    // 电话
    private String phone;

    // 性别
    private String gender;

    // 疗病历史
    private String medicalHistory;

    // 关联医生（ALTER TABLE 后加的外键）
    private Integer doctorId;
}

