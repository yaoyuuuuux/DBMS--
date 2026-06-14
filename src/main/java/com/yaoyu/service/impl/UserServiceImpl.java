package com.yaoyu.service.impl;


import com.yaoyu.entity.Patient;
import com.yaoyu.entity.User;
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
        userMapper.deleteById(userId);
    }
}

