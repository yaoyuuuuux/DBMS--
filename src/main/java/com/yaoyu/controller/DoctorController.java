package com.yaoyu.controller;

import com.yaoyu.common.Result;
import com.yaoyu.entity.Doctor;
import com.yaoyu.entity.DoctorStats;
import com.yaoyu.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 医生控制器
 */
@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    /**
     * 查询所有医生（患者浏览医生列表）
     * GET /doctor/list
     */
    @GetMapping("/list")
    public Result<List<Doctor>> list() {
        return Result.success(doctorService.findAll());
    }

    /**
     * 根据科室ID查询医生
     * GET /doctor/dept/{deptId}
     */
    @GetMapping("/dept/{deptId}")
    public Result<List<Doctor>> listByDept(@PathVariable Integer deptId) {
        return Result.success(doctorService.findByDeptId(deptId));
    }

    /**
     * 根据ID查询单个医生
     * GET /doctor/get/{id}
     */
    @GetMapping("/get/{id}")
    public Result<Doctor> getById(@PathVariable Integer id) {
        return Result.success(doctorService.findById(id));
    }

    /**
     * 新增医生（管理员功能）
     * POST /doctor/add
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Doctor doctor) {
        doctorService.insert(doctor);
        return Result.success("新增医生成功", null);
    }

    /**
     * 更新医生信息（管理员功能）
     * PUT /doctor/update
     */
    @PutMapping("/update")
    public Result<String> update(@RequestBody Doctor doctor) {
        doctorService.updateById(doctor);
        return Result.success("更新成功", null);
    }

    /**
     * 删除医生（触发器 prevent_doctor_deletion 会阻止有未完成预约的删除）
     * DELETE /doctor/delete/{id}
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        doctorService.deleteById(id);
        return Result.success("删除成功", null);
    }

    /**
     * 【视图】查询所有医生统计信息
     * GET /doctor/stats
     */
    @GetMapping("/stats")
    public Result<List<DoctorStats>> stats() {
        return Result.success(doctorService.findAllStats());
    }
}
