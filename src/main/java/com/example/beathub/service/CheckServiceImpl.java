package com.example.beathub.service;

import com.example.beathub.mapper.CheckMapper;
import com.example.beathub.vo.voWorkUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckServiceImpl implements CheckService{
    @Autowired
    private CheckMapper mapper;

    @Override
    public List<voWorkUser> findAllWork(String worksort) {
        return mapper.findAllWork(worksort);
    }
}
