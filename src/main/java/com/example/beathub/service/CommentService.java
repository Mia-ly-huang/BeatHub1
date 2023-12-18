package com.example.beathub.service;

import com.example.beathub.entity.CommentInfo;
import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voUserWorkComment;
import com.example.beathub.vo.voUserWorkLike;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface CommentService {
    List<voUserWorkComment>findAllComment();
    List<voUserWorkComment> findCommentByUname(String uname);
    Integer deleteById(Integer cmid);

    List<voUserWorkComment> findCommentById(Integer cmid);

    //    pageNum：当前是第几页，pageSize：每一页展示多少条数据
    PageInfo<voUserWorkComment> findCommentPages(Integer pageNum, Integer pageSize, String uname);

    List<voUserWorkComment> findvideoComment();

    List<voUserWorkComment> findmusicComment();

    List<voUserWorkComment> findtextComment();

    List<voUserWorkComment>findscoreComment();
    Integer insertComment(voUserWorkComment com);

    List<voUserWorkComment> findonlyComment(String workid);
    List<voUserWorkComment> getCommentCount(Integer workid);


}
