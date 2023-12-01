package com.example.beathub.service;

import com.example.beathub.entity.UserInfo;

import java.util.List;

public interface UserService {
    List<UserInfo> findAllUser();
    UserInfo findUserBYID(Integer stuid);
    Integer deleteBYID(Integer stuid);
    Integer updateUser(UserInfo user);

}
