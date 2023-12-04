package com.example.beathub.vo;
import lombok.Data;
import java.sql.Timestamp;
import java.sql.Date;
@Data
public class voUserWorkLike {
    private Integer likeid;
    private Integer workid;
    private Integer uid;
    private Date create_date;
    private String uname;
    private boolean usex;
    private String uinterest;
    private String phone;

    private String workname;

    private String worksort;
    private String state;
    private String cover;
    private Integer videocount;
    private Integer commentcount;
    private Integer textcount;
    private Integer musiccount;

}

