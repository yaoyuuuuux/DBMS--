package com.yaoyu.controller;

import com.yaoyu.common.Result;
import com.yaoyu.entity.Department;
import com.yaoyu.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 科室控制器（管理员维护科室）
 */
@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    /**
     * 查询所有科室
     * GET /department/list
     */
    @GetMapping("/list")
    public Result<List<Department>> list() {
        return Result.success(departmentService.findAll());
    }

    /**
     * 根据ID查询单个科室
     * GET /department/get/{id}
     */
    @GetMapping("/get/{id}")
    public Result<Department> getById(@PathVariable Integer id) {
        return Result.success(departmentService.findById(id));
    }

    /**
     * 新增科室（管理员功能）
     * POST /department/add
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Department department) {
        departmentService.insert(department);
        return Result.success("新增科室成功", null);
    }

    /**
     * 更新科室（管理员功能）
     * PUT /department/update
     */
    @PutMapping("/update")
    public Result<String> update(@RequestBody Department department) {
        departmentService.updateById(department);
        return Result.success("更新成功", null);
    }

    /**
     * 删除科室（管理员功能）
     * DELETE /department/delete/{id}
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        departmentService.deleteById(id);
        return Result.success("删除成功", null);
    }
}
