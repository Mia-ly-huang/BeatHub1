package com.example.beathub.service;

import com.example.beathub.entity.CommentInfo;
import com.example.beathub.entity.CollectInfo;
import com.example.beathub.entity.CommentInfo;
import com.example.beathub.mapper.CommentMapper;
import com.example.beathub.vo.voUserWorkComment;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper mapper;

    @Override
    public List<voUserWorkComment> findAllComment() {
        List<voUserWorkComment> allComment = mapper.findAllComment();
        return allComment;
    }

    @Override
    public List<voUserWorkComment> findCommentByUname(String uname) {
        return mapper.findCommentByUname(uname);
    }

    @Override
    public Integer deleteById(Integer cmid) {
        return mapper.deleteById(cmid);
    }

    @Override
    public List<voUserWorkComment> findCommentById(Integer cmid) {
        return mapper.findCommentById(cmid);
    }

    @Override
    public PageInfo<voUserWorkComment> findCommentPages(Integer pageNum, Integer pageSize, String uname) {
        PageHelper.startPage(pageNum, pageSize);
        List<voUserWorkComment> lists = mapper.findCommentByUname(uname);
        PageInfo<voUserWorkComment> pageInfo = new PageInfo<>(lists);
        return pageInfo;
    }

    @Override
    public List<voUserWorkComment> findvideoComment() {
        return mapper.findvideoComment();
    }

    @Override
    public List<voUserWorkComment> findmusicComment() {
        return mapper.findmusicComment();
    }

    @Override
    public List<voUserWorkComment> findtextComment() {
        return mapper.findtextComment();
    }

    @Override
    public List<voUserWorkComment> findscoreComment() {
        return mapper.findscoreComment();
    }

    @Override
    public Integer insertComment(voUserWorkComment com) {
        return mapper.insertComment(com);
    }

    @Override
    public List<voUserWorkComment> findonlyComment(String workid) {
        return mapper.findonlyComment(workid);
    }

    @Override
    public List<voUserWorkComment> getCommentCount(Integer workid) {
        return mapper.getCommentCount(workid);
    }


}
