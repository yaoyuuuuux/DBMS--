package com.yaoyu.service.impl;

import com.yaoyu.entity.Doctor;
import com.yaoyu.entity.DoctorStats;
import com.yaoyu.mapper.DoctorMapper;
import com.yaoyu.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorMapper doctorMapper;

    @Override
    public List<Doctor> findAll() {
        return doctorMapper.findAll();
    }

    @Override
    public List<Doctor> findByDeptId(Integer deptId) {
        return doctorMapper.findByDeptId(deptId);
    }

    @Override
    public Doctor findById(Integer doctorId) {
        return doctorMapper.findById(doctorId);
    }

    @Override
    public void insert(Doctor doctor) {
        doctorMapper.insert(doctor);
    }

    @Override
    public void updateById(Doctor doctor) {
        doctorMapper.updateById(doctor);
    }

    @Override
    public void deleteById(Integer doctorId) {
        // 不捕获异常，让触发器异常传递到 GlobalExceptionHandler
        doctorMapper.deleteById(doctorId);
    }

    @Override
    public List<DoctorStats> findAllStats() {
        return doctorMapper.findAllStats();
    }
}
