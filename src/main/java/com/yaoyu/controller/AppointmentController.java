package com.yaoyu.controller;


import com.yaoyu.common.Result;
import com.yaoyu.entity.Appointment;
import com.yaoyu.entity.AppointmentDetail;
import com.yaoyu.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 预约控制器
 */
@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;


    /**
     * 新增预约（患者功能）
     * POST /appointment/add
     * 如果触发器抛出异常（如号源已满），将自动由 GlobalExceptionHandler 捕获并返回错误信息
     */
    @PostMapping("/add")
    public Result<String> addAppointment(@RequestBody Appointment appointment) {
        appointmentService.addAppointment(appointment);
        return Result.success("预约成功！", null);
    }

    //这里的@GetMapping注解表示接收前端的GET请求，并返回所有预约信息
    /**
     * 查询所有预约（管理员功能）
     * GET /appointment/list
     */
    @GetMapping("/list")
    public Result<List<Appointment>> list() {
        return Result.success(appointmentService.findAll());
    }

    /**
     * 根据患者ID查询预约（患者查看历史预约）
     * GET /appointment/patient/{patientId}
     */
    @GetMapping("/patient/{patientId}")
    public Result<List<Appointment>> listByPatient(@PathVariable Integer patientId) {
        return Result.success(appointmentService.findByPatientId(patientId));
    }

    /**
     * 根据医生ID查询预约（医生查看自己的预约）
     * GET /appointment/doctor/{doctorId}
     */
    @GetMapping("/doctor/{doctorId}")
    public Result<List<Appointment>> listByDoctor(@PathVariable Integer doctorId) {
        return Result.success(appointmentService.findByDoctorId(doctorId));
    }

    /**
     * 更新预约状态（医生功能：pending → confirmed/completed）
     * PUT /appointment/status/{appId}?status=confirmed
     */
    @PutMapping("/status/{appId}")
    public Result<String> updateStatus(@PathVariable Integer appId, @RequestParam String status) {
        appointmentService.updateStatus(appId, status);
        return Result.success("状态更新成功", null);
    }

    /**
     * 删除预约
     * DELETE /appointment/delete/{appId}
     */
    @DeleteMapping("/delete/{appId}")
    public Result<String> delete(@PathVariable Integer appId) {
        appointmentService.deleteById(appId);
        return Result.success("删除成功", null);
    }

    /**
     * 【视图】查询所有预约详情（患者-医生-时间直观展示）
     * GET /appointment/details
     */
    @GetMapping("/details")
    public Result<List<AppointmentDetail>> listDetails() {
        return Result.success(appointmentService.findAllDetails());
    }

    /**
     * 【视图】根据患者ID查询详情
     * GET /appointment/details/patient/{patientId}
     */
    @GetMapping("/details/patient/{patientId}")
    public Result<List<AppointmentDetail>> detailsByPatient(@PathVariable Integer patientId) {
        return Result.success(appointmentService.findDetailsByPatientId(patientId));
    }

    /**
     * 【视图】根据医生ID查询详情
     * GET /appointment/details/doctor/{doctorId}
     */
    @GetMapping("/details/doctor/{doctorId}")
    public Result<List<AppointmentDetail>> detailsByDoctor(@PathVariable Integer doctorId) {
        return Result.success(appointmentService.findDetailsByDoctorId(doctorId));
    }
}


