package com.example.beathub.service;

import com.example.beathub.mapper.CommentMapper;
import com.example.beathub.vo.voUserWorkCollect;
import com.example.beathub.vo.voUserWorkComment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService{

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
}

