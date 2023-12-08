package com.example.beathub.service;

import com.example.beathub.entity.AdminInfo;
import com.example.beathub.entity.UserInfo;
import com.example.beathub.entity.log_info;

import java.util.List;

public interface LoginpowerService {
    List<log_info> findLogInfo();
    List<AdminInfo> findLoginInfo(String adminname);

}
