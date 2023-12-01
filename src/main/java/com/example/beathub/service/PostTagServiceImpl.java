package com.example.beathub.service;

import com.example.beathub.mapper.PostTagMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PostTagServiceImpl implements PostTagService{
    @Autowired
    private PostTagMapper mapper;
}
