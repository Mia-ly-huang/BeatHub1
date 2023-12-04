package com.example.beathub.service;

import com.example.beathub.entity.AdminInfo;

import java.util.List;

public interface AdminService {
    List<AdminInfo> findAllAdmin(String adminname);
    AdminInfo findAdminBYID(Integer adminid);


    Integer deleteBYID(Integer adminid);



    Integer updateAdmin(AdminInfo admin);

}
