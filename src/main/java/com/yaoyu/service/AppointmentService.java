package com.yaoyu.service;

import com.yaoyu.entity.Appointment;
import com.yaoyu.entity.AppointmentDetail;

import java.util.List;

public interface AppointmentService {

    // 新增预约（异常由全局处理器捕获）
    void addAppointment(Appointment appointment);

    // 查询所有预约（管理员）
    List<Appointment> findAll();

    // 根据患者ID查询预约（患者查看历史）
    List<Appointment> findByPatientId(Integer patientId);

    // 根据医生ID查询预约（医生查看自己的预约）
    List<Appointment> findByDoctorId(Integer doctorId);

    // 更新预约状态（医生修改状态）
    void updateStatus(Integer appId, String status);

    // 删除预约
    void deleteById(Integer appId);

    // 【视图】查询所有预约详情（患者-医生-时间）
    List<AppointmentDetail> findAllDetails();

    // 【视图】根据患者ID查询详情
    List<AppointmentDetail> findDetailsByPatientId(Integer patientId);

    // 【视图】根据医生ID查询详情
    List<AppointmentDetail> findDetailsByDoctorId(Integer doctorId);
}

