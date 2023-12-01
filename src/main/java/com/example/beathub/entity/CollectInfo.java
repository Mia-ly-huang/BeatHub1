package com.example.beathub.entity;

import lombok.Data;

import java.util.Date;

@Data

public class CollectInfo {
    private Integer collectid;
    private Date create_date;
    private Integer workid;
    private Integer uid;

}
