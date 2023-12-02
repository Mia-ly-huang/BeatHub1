package com.example.beathub.service;

import com.example.beathub.entity.CommentInfo;
import com.example.beathub.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService{

    @Autowired
    private CommentMapper mapper;

    @Override
    public List<CommentInfo> findAllComment() {
        List<CommentInfo> allComment = mapper.findAllComment();
        return allComment;
    }

    @Override
    public CommentInfo findCommentById(Integer cmid) {
        CommentInfo info = mapper.findCommentById(cmid);
        return info;
    }

    @Override
    public Integer deleteById(Integer cmid) {
        return mapper.deleteById(cmid);
    }

}

