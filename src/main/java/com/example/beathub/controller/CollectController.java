package com.example.beathub.controller;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.service.CollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    public List<CollectInfo> findAllCollect(String workname){
        return service.findAllCollect();
    }
    @GetMapping("/del/{id}")
    public Integer deleteByName(@PathVariable("id") String workname){
        return service.deletaByName(workname);
    }
}
