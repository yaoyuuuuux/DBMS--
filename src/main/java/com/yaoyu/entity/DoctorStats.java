package com.yaoyu.entity;

import lombok.Data;

/**
 * 医生统计视图实体类
 * 对应数据库视图 vw_doctor_stats
 * 用于展示每位医生的预约统计信息
 *
 * 注意：这是只读的视图对象，只用于查询展示
 */
@Data
public class DoctorStats {

    // 医生编号 (对应视图列 d.doctor_id)
    private Integer doctorId;

    // 医生姓名 (对应视图列 d.doctor_name，来自 doctors 表)
    private String doctorName;

    // 每日最大接诊量 (对应视图列 d.max_patients)
    private Integer maxPatients;

    // 该医生的总预约数 (对应视图列 COUNT(a.app_id) as total_appointments)
    private Integer totalAppointments;
}
