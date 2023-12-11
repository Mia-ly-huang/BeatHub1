package com.example.beathub.controller;

import com.example.beathub.entity.Tag;
import com.example.beathub.service.TagService;
import com.example.beathub.vo.voWorkUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tag")
@CrossOrigin
public class TagController {
    @Autowired
    private TagService service;

    /**
     * 查询所有 tag http://localhost:8080/tag/list
     */
    @GetMapping("/list")
        public List<Tag> getAllTags(String tagname){
            return service.findAllTag(tagname);
        }
    /**
     * 点击tag类别可以显示该类别下所有乐曲 ：http://localhost:8080/tag/get/#{tagid}
     * @param tagid
     * @return
     */
    @GetMapping("/get/{tagid}")
    public List<voWorkUser> getMusicByTagID(@PathVariable("tagid") Integer tagid){
        return service.findMusicByTagID(tagid);
    }
}
