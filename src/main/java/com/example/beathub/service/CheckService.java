package com.example.beathub.service;

import com.example.beathub.vo.voWorkUser;

import java.util.List;

public interface CheckService {
    List<voWorkUser> findAllWork(String worksort);
}
