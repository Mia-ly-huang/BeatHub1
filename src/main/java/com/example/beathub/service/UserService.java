package com.example.beathub.service;

import com.example.beathub.entity.UserInfo;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface UserService {
    PageInfo<UserInfo> findUserPages(Integer pageNum, Integer pageSize, String uname);
    List<UserInfo> findAllUser(String uname);
    UserInfo findUserBYID(Integer uid);
    Integer deleteBYID(Integer uid);
    Integer updateUser(UserInfo user);
    Integer insertUser(UserInfo user);
    UserInfo findUserBYNAME(String uname);
}
