package com.yaoyu.entity;

import lombok.Data;
import java.util.Date;

/**
 * 预约详情视图实体类
 * 对应数据库视图 vw_appointment_details
 * 用于展示"患者 - 医生 - 时间"的直观信息，证明使用了视图
 *
 * 注意：这是只读的视图对象，不对应任何单张表，只用于查询展示
 */
@Data
public class AppointmentDetail {

    // 预约编号 (a.app_id)
    private Integer appId;

    // 患者ID (a.patient_id) —— 新增，可直接用于 WHERE 过滤
    private Integer patientId;

    // 医生ID (a.doctor_id) —— 新增，可直接用于 WHERE 过滤
    private Integer doctorId;

    // 患者姓名 (p.patient_name，来自 patients 表)
    private String patientName;

    // 医生姓名 (d.doctor_name，来自 doctors 表)
    private String doctorName;

    // 医生专长 (d.specialty，来自 doctors 表)
    private String specialty;

    // 预约时间 (a.app_time)
    private Date appTime;

    // 预约状态 (a.status)
    private String status;
}
