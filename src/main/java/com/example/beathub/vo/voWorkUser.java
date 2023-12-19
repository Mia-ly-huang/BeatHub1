package com.example.beathub.vo;

import lombok.Data;
import org.w3c.dom.Text;

import java.sql.Timestamp;
import java.util.Date;
@Data
public class voWorkUser {
    private Integer workid;
    private String workname;
    private String introduction;
    private String worksort;
    private String state;
    private String work;
    private String cover;
    private Date create_date;
    private Integer uid;
    private String uname;
    private String uimage;
    private String tagname;
    private Integer tagid;
    private String tagenglish;
   

}
