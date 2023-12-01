package com.example.beathub.service;

import com.example.beathub.mapper.CommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl<voUserWorkComment> implements CommentService{

    @Autowired
    private CommentMapper mapper;

    @Override
    public List<voUserWorkComment> findAllComment() {
        List<voUserWorkComment> allComment = (List<voUserWorkComment>) mapper.findAllComment();
        return allComment;
    }

    @Override
    public List<voUserWorkComment> findCommentById(Integer cmid) {
        return (List<voUserWorkComment>) mapper.findCommentById(cmid);
    }

    @Override
    public List findCommentByName(String workname) {
        return null;
    }


}
