package com.example.beathub.controller;

import com.example.beathub.entity.CommentInfo;
import com.example.beathub.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("comment")
@CrossOrigin
public class CommentController<voUserWorkComment> {
    @Autowired
    private CommentService service;

    /**
     *
     * 返回所有评论信息 http://localhost:8080/comment/list
     */
    @GetMapping("list")
    public List<CommentInfo> findAllComment(){
        return service.findAllComment();
    }

    @GetMapping("/del/{id}")
    public Integer deleteById(@PathVariable("id") Integer cmid){return  service.deleteById(cmid);}
}
