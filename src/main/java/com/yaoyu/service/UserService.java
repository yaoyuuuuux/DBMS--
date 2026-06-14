package com.yaoyu.service;


import com.yaoyu.entity.User;

import java.util.List;

/**
 * 用户业务逻辑接口
 */
public interface UserService {

    // 用户注册
    void register(User user);

    // 用户登录
    User login(String username, String password);

    // 患者登录（返回包含 patientId 的用户信息）
    User loginAsPatient(String username, String password);



    // 查询所有用户（管理员功能）
    List<User> findAll();


    // 更新用户信息（管理员功能）
    void updateById(User user);

    // 删除用户（管理员功能）
    void deleteById(Integer userId);
}

