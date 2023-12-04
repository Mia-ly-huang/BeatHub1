package com.example.beathub.entity;

import lombok.Data;

import java.util.Date;

@Data

public class CommentInfo {
    private Integer cmid;
    private String cmcontent;
    private Date create_date;
    private Integer workid;
    private Integer uid;
}
