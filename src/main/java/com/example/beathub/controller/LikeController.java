package com.example.beathub.controller;

import com.example.beathub.entity.LikeInfo;
import com.example.beathub.service.LikeService;
import com.example.beathub.vo.voUserWorkLike;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("like")
@CrossOrigin
public class LikeController {
    @Autowired
    private LikeService service;

    /**
     * 分页功能
     *
     * @param pageNum
     * @param pageSize
     * @param workname
     * @return
     */
    @GetMapping("/pages")
    public PageInfo<voUserWorkLike> getPagesLike(Integer pageNum, Integer pageSize, String workname) {
        PageInfo<voUserWorkLike> pageInfo = service.findLikePages(pageNum, pageSize, workname);
        return pageInfo;
    }

    /**
     * 专栏点赞排名 http://localhost:8080/like/textlike
     *
     * @return
     */
    @GetMapping("/textlike")
    public List<voUserWorkLike> findTextLike() {
        return service.findtextLike();
    }

    /**
     * 乐谱点赞排名 http://localhost:8080/like/scorelike
     *
     * @return
     */
    @GetMapping("/scorelike")
    public List<voUserWorkLike> findScoreLike() {
        return service.findscoreLike();
    }

    /**
     * 乐曲点赞排名 http://localhost:8080/like/musiclike
     *
     * @return
     */
    @GetMapping("/musiclike")
    public List<voUserWorkLike> findMusicLike() {
        return service.findmusicLike();
    }

    /**
     * 视频点赞排名 http://localhost:8080/like/videolike
     *
     * @return
     */
    @GetMapping("/videolike")
    public List<voUserWorkLike> findVideoLike() {
        return service.findvideoLike();
    }

    /**
     * 返回所有点赞信息 http://localhost:8080/like/list
     */
//    @GetMapping("/list")
//    public List<voUserWorkLike> getAllLike(){
//        List<voUserWorkLike> infoList = service.findAllLike();
//        return infoList;
//    }
    @GetMapping("/list")
    public List<voUserWorkLike> getAllLike(String workname) {
        List<voUserWorkLike> infoList = service.findLikeByName(workname);
        return infoList;
    }

    @GetMapping("/del/{likeid}")
    public Integer deleteBylikeid(@PathVariable("likeid") Integer likeid) {
        return service.deleteBylikeid(likeid);
    }

    /**
     * 用户点赞某作品  http://localhost:8080/like/add
     *
     * @param likeInfo
     * @return
     */
    @PostMapping("add")
    public Integer addLike(voUserWorkLike likeInfo) {
        return service.insertLike(likeInfo);
    }


    /**
     * 用户取消点赞  http://localhost:8080/like/delete
     *
     * @param uname
     * @param workid
     * @return
     */
    @GetMapping("/delete/{uname}/{workid}")
    public Integer deletelike(@PathVariable("uname") String uname, @PathVariable("workid") Integer workid) {
        return service.deleteLike(uname, workid);
    }

    /**
     * 作品点赞数量（用户）
     *
     * @param workid
     * @return
     */
    @GetMapping("/LikeCount/{workid}")
    public List<voUserWorkLike> getCount(@PathVariable Integer workid) {

        return service.getLikeCount(workid);
    }

    /**
     * 返回个人点赞信息 http://localhost:8080/like/query/{uname}
     */

    @GetMapping("/query/{uname}")
    public List<voUserWorkLike> getAllLikeBYNAME(@PathVariable("uname") String uname){
        List<voUserWorkLike> infoList = service.findAllLikeBYNAME(uname);
        return infoList;
    }

}