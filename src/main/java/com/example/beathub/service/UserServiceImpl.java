package com.example.beathub.service;

import com.example.beathub.entity.UserInfo;
import com.example.beathub.mapper.UserMapper;
import com.example.beathub.vo.voUserWorkLike;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private  UserMapper mapper;

    @Override
    public PageInfo<UserInfo> findUserPages(Integer pageNum, Integer pageSize, String uname) {
        PageHelper.startPage(pageNum,pageSize);
        List<UserInfo> lists = mapper.findAllUser(uname);
        PageInfo<UserInfo> pageInfo = new PageInfo<>(lists);
        return pageInfo;
    }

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
    @Override
    public Integer insertUser(UserInfo user) {
        return mapper.insertUser(user);
    }
    @Override
    public UserInfo findUserBYNAME(String uname) {
        return mapper.findUserBYNAME(uname);
    }
}
