package com.example.beathub.controller;

import com.example.beathub.service.CollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("collect")
@CrossOrigin
public class CollectController {
    @Autowired
    private CollectService service;
}
