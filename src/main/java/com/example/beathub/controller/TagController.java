package com.example.beathub.controller;

import com.example.beathub.entity.Tag;
import com.example.beathub.entity.UserInfo;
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

    /**
     * 根据主键编号删除标签信息：http://localhost:8080/del/#{id}
     * @param tagid
     * @return
     */
    @GetMapping("/del/{id}")
    public Integer deleteBYID(@PathVariable("id") Integer tagid){
        return service.deleteBYID(tagid);
    }

    /**
     * 修改标签信息： http://localhost:8080/tag/update post请求
     * @param tag
     * @return
     */
    @PostMapping("update")
    public Integer updateTag(@RequestBody Tag tag){
        return service.updateTag(tag);
    }

    @GetMapping("/get1/{id}")
    public Tag getTagBYID(@PathVariable("id") Integer tagid){
        Tag tag =service.findTagBYID(tagid);
        return tag;
    }

    /**
     * 添加标签信息：  http://localhost:8080/tag/odd post请求
     * @param tag
     * @return
     */


    @PostMapping("add")
    public Integer addTag(@RequestBody Tag tag){
        return service.insertTag(tag);
    }
}
