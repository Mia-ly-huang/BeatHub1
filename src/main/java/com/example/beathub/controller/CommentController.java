package com.example.beathub.controller;

import com.example.beathub.entity.CommentInfo;
import com.example.beathub.entity.LikeInfo;
import com.example.beathub.service.CommentService;
import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voUserWorkComment;
import com.example.beathub.vo.voUserWorkLike;
import com.example.beathub.vo.voWorkUser;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("comment")
@CrossOrigin
public class CommentController {
    @Autowired
    private CommentService service;
    @GetMapping("/pages")
    public PageInfo<voUserWorkComment> getPagesComment(Integer pageNum, Integer pageSize, String uname){
        PageInfo<voUserWorkComment> pageInfo = service.findCommentPages(pageNum,pageSize,uname);
        return pageInfo;
    }
    /**
     * 返回所有评论乐谱信息 http://localhost:8080/comment/scorecomment
     */
    @GetMapping("/scorecomment")
    public List<voUserWorkComment> findScoreComment(){
        return service.findscoreComment();
    }
    /**
     * 返回所有评论专栏信息 http://localhost:8080/comment/textcomment
     */
    @GetMapping("/textcomment")
    public List<voUserWorkComment> findTextComment(){
        return service.findtextComment();
    }
    /**
     * 返回所有评论视频信息 http://localhost:8080/comment/videocomment
     */
    @GetMapping("/videocomment")
    public List<voUserWorkComment> findVideoComment(){
        return service.findvideoComment();
    }
    /**
     * 返回所有评论乐曲信息 http://localhost:8080/comment/musiccomment
     */
    @GetMapping("/musiccomment")
    public List<voUserWorkComment> findMusicComment(){
        return service.findmusicComment();
    }
    /**
     * 返回所有评论信息 http://localhost:8080/comment/list
     */

    @GetMapping("list")
    public List<voUserWorkComment> findCommentByUname(String uname) {

        return service.findCommentByUname(uname);
    }

    @GetMapping("/del/{id}")
    public Integer deleteById(@PathVariable("id") Integer cmid) {
        return service.deleteById(cmid);
    }

    @GetMapping("/get/{id}")
    public voUserWorkComment getComment(@PathVariable("id") Integer cmid) {
        return service.findCommentById(cmid).get(0);
    }

    /**
     * 用户评论作品  http://localhost:8080/comment/add
     * @param
     * @return
     */
    @PostMapping("add")
    public Integer addCom(voUserWorkComment com) {
        return service.insertComment(com);
    }

    /**
     * 前端评论的特定作品内容反显：http://localhost:8080/comment/find/#{workid}
     * @param workid
     * @return
     */
    @GetMapping("find/{workid}")
    public List<voUserWorkComment> findonlyComment(@PathVariable String workid){
        return service.findonlyComment(workid);
    }

    /**
     * 反显评论数
     * @param workid
     * @return
     */
    @GetMapping("commentCount/{workid}")
    public List<voUserWorkComment> getCommentCount(@PathVariable Integer workid){
        return service.getCommentCount(workid);
    }
}
