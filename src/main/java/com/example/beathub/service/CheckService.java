package com.example.beathub.service;

import com.example.beathub.vo.voWorkUser;

import java.util.List;

public interface CheckService {
    List<voWorkUser> findAllVideo();
    List<voWorkUser> findAllScore();
    List<voWorkUser> findAllMusic();
    List<voWorkUser> findAllText();
    Integer updateVideo(Integer workid);

}
