package com.yaoyu.entity;


import lombok.Data;

@Data
public class User {
    private Integer userId;
    private String username;
    private String password;
    private String role; // 'patient', 'doctor', 'admin'
    
    // 患者ID（仅当 role='patient' 时有值）
    private Integer patientId;
}
