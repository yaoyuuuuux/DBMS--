package com.yaoyu.service.impl;

import com.yaoyu.entity.Appointment;
import com.yaoyu.entity.AppointmentDetail;
import com.yaoyu.mapper.AppointmentMapper;
import com.yaoyu.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service //将此类交给Spring管理，成为IOC容器中的Bean对象
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired //给要调用的类找Bean对象
    private AppointmentMapper appointmentMapper;

    @Override
    @Transactional // 开启事务：触发器抛出异常时，数据库自动回滚
    public void addAppointment(Appointment appointment) {
        // 直接调用 Mapper，不捕获异常
        // 如果触发器抛出异常，会自动传递到 GlobalExceptionHandler 处理
        appointmentMapper.insert(appointment);
    }

    @Override
    public List<Appointment> findAll() {
        return appointmentMapper.findAll();
    }

    @Override
    public List<Appointment> findByPatientId(Integer patientId) {
        return appointmentMapper.findByPatientId(patientId);
    }

    @Override
    public List<Appointment> findByDoctorId(Integer doctorId) {
        return appointmentMapper.findByDoctorId(doctorId);
    }

    @Override
    public void updateStatus(Integer appId, String status) {
        appointmentMapper.updateStatus(appId, status);
    }

    @Override
    public void deleteById(Integer appId) {
        appointmentMapper.deleteById(appId);
    }

    @Override
    public List<AppointmentDetail> findAllDetails() {
        return appointmentMapper.findAllDetails();
    }

    @Override
    public List<AppointmentDetail> findDetailsByPatientId(Integer patientId) {
        return appointmentMapper.findDetailsByPatientId(patientId);
    }

    @Override
    public List<AppointmentDetail> findDetailsByDoctorId(Integer doctorId) {
        return appointmentMapper.findDetailsByDoctorId(doctorId);
    }
}

