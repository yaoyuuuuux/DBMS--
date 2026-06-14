package com.yaoyu.entity;

import lombok.Data;

/**
 * 科室实体类
 * 对应数据库 departments 表
 */
@Data
public class Department {
    // 科室编号 (主键)
    private Integer deptId;

    // 科室名称
    private String deptName;

    // 科室地址
    private String location;

    // 科室主任医生
    private String headDoctor;

    // 科室介绍
    private String description;
}

