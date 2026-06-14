package com.yaoyu.controller;

import com.yaoyu.common.Result;
import com.yaoyu.entity.User;
import com.yaoyu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //表明是请求控制类
// @RestController和@Controller的区别是@RestController注解相当于@ResponseBody和@Controller的组合
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    //    @GetMapping("/find/{username}")
//    public User getUserByUsername(@PathVariable String username,String password) {
//        return userService.findByUsername(username, password);
//    }

    //@PostMapping适合提交敏感数据，密码不会出现在URL中
    /**
     * 用户注册
     * POST /user/register
     */
    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        userService.register(user);
        return Result.success("注册成功", null);
    }

    /**
     * 用户登录（所有角色共用此接口）
     * POST /user/login
     * 返回用户信息（删除密码），前端根据 role 字段跳转到不同页面
     */
    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        // 先查询用户信息，获取 role
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        
        if (loginUser != null) {
            // 如果是患者，需要额外查询 patientId
            if ("patient".equals(loginUser.getRole())) {
                loginUser = userService.loginAsPatient(user.getUsername(), user.getPassword());
            }
            loginUser.setPassword(null); // 不返回密码字段
            return Result.success("登录成功", loginUser);
        } else {
            return Result.error(401, "用户名或密码错误");
        }
    }



    /**
     * 查询所有用户（管理员功能）
     * GET /user/list
     */
    @GetMapping("/list")
    public Result<List<User>> list() {
        List<User> users = userService.findAll();
        return Result.success(users);
    }

    /**
     * 更新用户信息（管理员功能）
     * PUT /user/update
     */
    @PutMapping("/update")
    public Result<String> update(@RequestBody User user) {
        userService.updateById(user);
        return Result.success("更新成功", null);
    }

    /**
     * 删除用户（管理员功能）
     * DELETE /user/delete/{id}
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        userService.deleteById(id);
        return Result.success("删除成功", null);
    }
}

