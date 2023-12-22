package com.example.beathub.entity;

import lombok.Data;

import java.util.Date;

@Data
public class UserInfo {
    private Integer uid;
    private String uname;
    private String upassword;
    private boolean usex;
    private String uinterest;
    private String udate;
    private String phone;

}
