package com.yaoyu.service.impl;


import com.yaoyu.entity.Doctor;
import com.yaoyu.entity.Patient;
import com.yaoyu.entity.User;
import com.yaoyu.mapper.DoctorMapper;
import com.yaoyu.mapper.PatientMapper;
import com.yaoyu.mapper.UserMapper;
import com.yaoyu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    public UserMapper userMapper;

    @Autowired
    public PatientMapper patientMapper;

    @Autowired
    public DoctorMapper doctorMapper;

    @Override
    public void register(User user) {
        // 1. 先插入用户记录
        userMapper.insert(user);
        
        // 2. 如果是患者角色，自动创建患者记录
        if ("patient".equals(user.getRole())) {
            Patient patient = new Patient();
            patient.setUserId(user.getUserId()); // 关联到刚创建的用户
            patient.setPatientName(user.getUsername()); // 默认使用用户名作为患者姓名
            patientMapper.insert(patient);
        }
    }

    @Override
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username, password);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    @Override
    public User loginAsPatient(String username, String password) {
        User user = userMapper.findByUsername(username, password);
        if (user != null && user.getPassword().equals(password) && "patient".equals(user.getRole())) {
            // 查询对应的患者记录
            Patient patient = patientMapper.findByUserId(user.getUserId());
            if (patient != null) {
                // 将 patientId 设置到 User 对象中返回给前端
                user.setPatientId(patient.getPatientId());
            }
            return user;
        }
        return null;
    }


    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }


    @Override
    public void updateById(User user) {
        userMapper.updateById(user);
    }

    @Override
    public void deleteById(Integer userId) {
        // 1. 先查询用户角色
        User user = userMapper.findById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        // 2. 根据角色删除关联的子表记录
        if ("doctor".equals(user.getRole())) {
            // 如果是医生：
            
            // 2.1 先查询医生的 doctor_id
            Doctor doctor = doctorMapper.findByUserId(userId);
            if (doctor != null) {
                // 2.2 解除 patients 表中对该医生的引用
                // 将关联的患者记录的 doctor_id 设为 NULL
                patientMapper.clearDoctorId(doctor.getDoctorId());
            }
            
            // 2.3 删除 doctors 表的记录
            // 这里会触发 trigger prevent_doctor_deletion
            // 如果有未完成的预约，触发器会抛出异常，阻止删除
            doctorMapper.deleteByUserId(userId);
            
        } else if ("patient".equals(user.getRole())) {
            // 如果是患者，先删除 patients 表的记录
            patientMapper.deleteByUserId(userId);
        }
        
        // 3. 最后删除 users 表的记录
        userMapper.deleteById(userId);
    }
}

