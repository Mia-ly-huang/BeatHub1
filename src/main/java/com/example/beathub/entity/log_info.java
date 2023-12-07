package com.example.beathub.entity;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class log_info {
    private Integer log_id;
    private Integer uid;
    private String log_content;
    private String ip_address;
    private String OS;
    private String IE;
    private Timestamp log_createDate;
    private String remark;
}
