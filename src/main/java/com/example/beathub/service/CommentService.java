package com.example.beathub.service;

import com.example.beathub.entity.CommentInfo;
import com.example.beathub.vo.voUserWorkComment;

import java.util.List;
public interface CommentService {
    List<voUserWorkComment>findAllComment();
    List<voUserWorkComment> findCommentByUname(String uname);
    Integer deleteById(Integer cmid);
}
