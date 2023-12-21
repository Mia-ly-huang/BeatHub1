package com.example.beathub.controller;

import com.example.beathub.entity.CollectInfo;
import com.example.beathub.service.CollectService;
import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voUserWorkComment;
import com.example.beathub.vo.voUserWorkLike;
import com.example.beathub.vo.voWorkUser;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Param;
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
     * 返回所有收藏乐谱信息 http://localhost:8080/collect/scorecollect
     */
    @GetMapping("/scorecollect")
    public List<voUserWorkCollect> findScoreCollect(){
        return service.findscoreCollect();
    }

    /**
     * 返回所有收藏专栏信息 http://localhost:8080/collect/textcollect
     */
    @GetMapping("/textcollect")
    public List<voUserWorkCollect> findTextCollect(){
        return service.findtextCollect();
    }
    /**
     * 返回所有收藏乐曲信息 http://localhost:8080/collect/musiccollect
     */
    @GetMapping("/musiccollect")
    public List<voUserWorkCollect> findMusicCollect(){
        return service.findmusicCollect();
    }
    /**
     * 返回所有收藏视频信息 http://localhost:8080/collect/videocollect
     */
    @GetMapping("/videocollect")
    public List<voUserWorkCollect> findVideoCollect(){
        return service.findvideoCollect();
    }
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

    /**
     * 前端收藏作品信息：http://localhost:8080/collect/add
     * @param col
     * @return
     */
    @PostMapping("add")
    public Integer addcol(voUserWorkCollect col) {
        return service.insertcollect(col);
    }

    /**
     * http://localhost:8080/collect/delete
     * @param uname
     * @param workid
     * @return
     */
    @GetMapping("/delete/{uname}/{workid}")
    public Integer deleteCol(@PathVariable("uname") String uname,@PathVariable("workid") Integer workid){
        return service.deleteCollect(uname,workid);
    }

    @GetMapping("/list2")
    public List<voUserWorkCollect> getCol(String worksort,Integer uid){
        return service.getUserCollect(worksort,uid);
    }
}
