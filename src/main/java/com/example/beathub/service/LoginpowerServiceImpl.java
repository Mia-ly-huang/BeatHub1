package com.example.beathub.service;

import com.example.beathub.entity.log_info;
import com.example.beathub.mapper.LoginpowerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginpowerServiceImpl implements LoginpowerService{
    @Autowired
    private LoginpowerMapper mapper;

    @Override
    public List<log_info> findLogInfo() {
        return mapper.findLogInfo();
    }
}
