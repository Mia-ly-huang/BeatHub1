package com.example.beathub.service;

import com.example.beathub.entity.UserInfo;

import java.util.List;

public interface UserService {
    List<UserInfo> findAllUser(String unamer);
    UserInfo findUserBYID(Integer uid);
    Integer deleteBYID(Integer uid);
    Integer updateUser(UserInfo user);

}
