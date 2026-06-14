package com.yaoyu.mapper;

import com.yaoyu.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {

    // 基础操作：插入用户（注册）
    void insert(User user);
    //映射就是调用此方法就会执行对应SQL语句

    // 根据用户名和密码查询（用于登录逻辑）
    User findByUsername(String username, String password);

    // 根据 ID 查询用户
    User findById(Integer userId);

    // 查询所有用户（管理员用户列表）
    List<User> findAll();

    // 根据 ID 更新用户信息（管理员编辑用户）
    void updateById(User user);

    // 根据 ID 删除用户（管理员删除账号）
    void deleteById(Integer userId);
}

