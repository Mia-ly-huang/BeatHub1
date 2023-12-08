package com.example.beathub.entity;

import lombok.Data;

import java.util.Date;

@Data
public class AdminInfo {
        private Integer adminid;
        private String adminname;
        private String adminsort;
        private Date create_date;
        private String phone;
        private String adminword;
        private String password;
        private String introduce;
        private Date birthday;

    }
