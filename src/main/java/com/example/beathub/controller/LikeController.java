package com.example.beathub.controller;

import com.example.beathub.service.LikeService;
import com.example.beathub.vo.voUserWorkLike;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("like")
@CrossOrigin
public class LikeController {
    @Autowired
    private LikeService service;
    @GetMapping("/videolike")
    public List<voUserWorkLike> findVideoLike(){
        return service.findvideoLike();
    }

    /**
     *返回所有点赞信息 http://localhost:8080/like/list
     */
//    @GetMapping("/list")
//    public List<voUserWorkLike> getAllLike(){
//        List<voUserWorkLike> infoList = service.findAllLike();
//        return infoList;
//    }
    @GetMapping("/list")
    public List<voUserWorkLike> getAllLike(String workname){
        List<voUserWorkLike> infoList = service.findLikeByName(workname);
        return infoList;
    }
    @GetMapping("/del/{likeid}")
    public Integer deleteBylikeid(@PathVariable("likeid") Integer likeid){
        return service.deleteBylikeid(likeid);
    }
}
