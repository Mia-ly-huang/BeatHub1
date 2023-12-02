package com.example.beathub.service;

import com.example.beathub.entity.CommentInfo;
import com.example.beathub.vo.voUserWorkComment;

import java.util.List;
public interface CommentService {
    List<CommentInfo>findAllComment();
CommentInfo findCommentById(Integer cmid);

    Integer deleteById(Integer cmid);
}
