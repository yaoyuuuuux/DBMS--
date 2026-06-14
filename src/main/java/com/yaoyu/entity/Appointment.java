package com.yaoyu.entity;

import lombok.Data;

import java.util.Date;


/**
 * 预约实体类 (Entity)
 * 对应数据库中的 appointments 表
 */
@Data
public class Appointment {
    // 预约编号 (主键)
    private Integer appId;

    // 患者编号 (外键，对应 users 表中的 user_id)
    private Integer patientId;

    // 医生编号 (外键，对应 doctors 表中的 doctor_id)
    private Integer doctorId;

    // 预约时间
    private Date appTime;

    // 预约状态 (例如：'pending', 'confirmed', 'completed')
    private String status;

//    // AI 预诊内容 (存储 AI 产生的诊断建议)
//    private String aiPreDiagnosis;
}
