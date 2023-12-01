package com.example.beathub.service;

import com.example.beathub.mapper.TagMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TagServiceImpl implements TagService{
    @Autowired
    private TagMapper mapper;
}
