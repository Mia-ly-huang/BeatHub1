package com.example.beathub.controller;

import com.example.beathub.service.CheckService;
import com.example.beathub.vo.voWorkUser;
import org.apache.ibatis.annotations.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("check")
@CrossOrigin
public class CheckController {
    @Autowired
    private CheckService service;
    /**
     * 返回所有选定分类作品信息 http://localhost:8080/check/#{worksort}
     */
    @GetMapping("/video")
    public List<voWorkUser> findAllVideo(){
        return service.findAllVideo();
    }
    @GetMapping("/score")
    public List<voWorkUser> findAllScore(){
        return service.findAllScore();
    }
    @GetMapping("/music")
    public List<voWorkUser> findAllMusic(){
        return service.findAllMusic();
    }
    @GetMapping("/text")
    public List<voWorkUser> findAllText(){
        return service.findAllText();
    }

    /**
     * 修改审核作品审核信息：http://localhost:8080/check/pass
     * */
    @PostMapping("/pass")
    public Integer updateVideo(Integer workid){return service.updateVideo(workid);}
}
