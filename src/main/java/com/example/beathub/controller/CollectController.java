package com.example.beathub.controller;

import com.example.beathub.mapper.voUserWorkCollect;
import com.example.beathub.service.CollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("collect")
@CrossOrigin
public class CollectController {
    @Autowired
    private CollectService service;
    /**
     * 返回所有收藏信息 http://localhost:8080/collect/list
     */
    @GetMapping("/list")
    public  List<voUserWorkCollect> getAllCollect(String workname){
        List<voUserWorkCollect> infoList = service.findLikeByName(workname);
        return infoList;
    }
}
