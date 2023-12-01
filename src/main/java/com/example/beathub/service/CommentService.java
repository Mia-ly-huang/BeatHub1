package com.example.beathub.service;

import com.example.beathub.entity.CommentInfo;

import java.util.List;
public interface CommentService<voUserWorkComment> {
    List<voUserWorkComment>findAllComment();
    List<voUserWorkComment>findCommentById(Integer cmid);

    <voUserWorkComment> List<voUserWorkComment> findCommentByName(String workname);
}
