package com.example.beathub.controller;

import com.example.beathub.service.CheckService;
import com.example.beathub.vo.voWorkUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("check")
@CrossOrigin
public class CheckController {
    @Autowired
    private CheckService service;
    /**
     * 返回所有分类作品信息 http://localhost:8080/check/get/#{worksort}
     */
    @GetMapping("/get/{worksort}")
    public List<voWorkUser> findAllWork(String worksort){
        return service.findAllWork(worksort);
    }
}
