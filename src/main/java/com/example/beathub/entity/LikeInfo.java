package com.example.beathub.entity;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class LikeInfo {
    private Integer likeid;
    private Integer workid;
    private Integer uid;
    private Timestamp create_date;
}
