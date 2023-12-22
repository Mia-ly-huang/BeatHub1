package com.example.beathub.entity;

import lombok.Data;

import java.sql.Timestamp;
import java.util.Date;

@Data
public class LikeInfo {
    private Integer likeid;
    private Integer workid;
    private Integer uid;
    private String create_date;
}
