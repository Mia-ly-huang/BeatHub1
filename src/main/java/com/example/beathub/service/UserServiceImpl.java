package com.example.beathub.service;

import com.example.beathub.entity.UserInfo;
import com.example.beathub.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private  UserMapper mapper;

    @Override
    public List<UserInfo> findAllUser(String uname) {
        List<UserInfo> allUser= mapper.findAllUser(uname);
        return allUser;
    }


    @Override
    public UserInfo findUserBYID(Integer uid) {
        UserInfo info = mapper.findUserBYID(uid);
        return info;
    }

    @Override
    public Integer deleteBYID(Integer uid){
        return mapper.deleteBYID(uid);
    }

    @Override
    public Integer updateUser(UserInfo user) {
        return mapper.updateUser(user);
    }
}
