package com.yaoyu.mapper;


import com.yaoyu.entity.Appointment;
import com.yaoyu.entity.AppointmentDetail;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 预约相关的数据库操作接口
 */
@Mapper
public interface AppointmentMapper {

    // 插入一条新的预约记录（触发器会自动检查号源）
    void insert(Appointment appointment);

    // 查询所有预约记录（管理员用）
    List<Appointment> findAll();

    // 根据患者ID查询其所有预约（患者查看历史预约）
    List<Appointment> findByPatientId(Integer patientId);

    // 根据医生ID查询其所有预约（医生查看自己的预约）
    List<Appointment> findByDoctorId(Integer doctorId);

    // 更新预约状态（医生修改状态：pending → confirmed/completed）
    void updateStatus(Integer appId, String status);

    // 删除预约
    void deleteById(Integer appId);

    // 【视图查询】查询 vw_appointment_details 视图（展示患者-医生-时间直观信息）
    List<AppointmentDetail> findAllDetails();

    // 【视图查询】根据患者ID查询详情视图
    List<AppointmentDetail> findDetailsByPatientId(Integer patientId);

    // 【视图查询】根据医生ID查询详情视图
    List<AppointmentDetail> findDetailsByDoctorId(Integer doctorId);
}

