package com.example.beathub.controller;

import com.example.beathub.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("like")
@CrossOrigin
public class LikeController {
    @Autowired
    private LikeService service;
}
