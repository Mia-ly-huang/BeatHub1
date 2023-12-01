package com.example.beathub.service;

import com.example.beathub.mapper.CheckMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CheckServiceImpl implements CheckService{
    @Autowired
    private CheckMapper mapper;
}
