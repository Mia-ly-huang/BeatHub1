package com.example.beathub.service;

import com.example.beathub.mapper.WorkMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WorkServiceImpl implements WorkService{
    @Autowired
    private WorkMapper mapper;
}
