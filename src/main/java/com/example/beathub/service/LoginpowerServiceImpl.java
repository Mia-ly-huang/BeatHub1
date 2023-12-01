package com.example.beathub.service;

import com.example.beathub.mapper.LoginpowerMapper;
import org.springframework.beans.factory.annotation.Autowired;

public class LoginpowerServiceImpl implements LoginpowerService{
    @Autowired
    private LoginpowerMapper mapper;
}
