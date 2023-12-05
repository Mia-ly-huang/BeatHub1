package com.example.beathub.controller;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.service.CollectService;
import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voUserWorkComment;
import com.example.beathub.vo.voUserWorkLike;
import com.example.beathub.vo.voWorkUser;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("collect")
@CrossOrigin
public class CollectController {
    @Autowired
    private CollectService service;

    @GetMapping("/pages")
    public PageInfo<voUserWorkCollect> getPagesCollect(Integer pageNum, Integer pageSize, String workname){
        PageInfo<voUserWorkCollect> pageInfo = service.findCollectPages(pageNum,pageSize,workname);
        return pageInfo;
    }
    /**
     * 返回所有收藏信息 http://localhost:8080/collect/list
     */
    @GetMapping("/list")
    public List<voUserWorkCollect> findCollectByName(String workname){
        return service.findCollectByName(workname);
    }
    @GetMapping("/del/{id}")
    public Integer deleteByName(@PathVariable("id") String workname){
        return service.deletaByName(workname);
    }
    @GetMapping("/get/{id}")
    public voUserWorkCollect getCollect(@PathVariable("id") Integer collectid){
        return service.findCollectById(collectid).get(0);
    }
}
