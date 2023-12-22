package com.example.beathub.entity;

import lombok.Data;

import java.util.Date;

@Data
public class AdminInfo {
        private Integer adminid;
        private String adminname;
        private String adminsort;
        private String create_date;
        private String phone;
        private String adminword;
        private String password;
        private String introduce;
        private Date birthday;

    }
