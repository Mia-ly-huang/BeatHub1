package com.example.beathub.controller;

import com.example.beathub.service.CheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("check")
@CrossOrigin
public class CheckController {
    @Autowired
    private CheckService service;
}
