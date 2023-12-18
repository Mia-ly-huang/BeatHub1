package com.example.beathub.mapper;


import com.example.beathub.entity.Tag;
import com.example.beathub.vo.voWorkUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Mapper
public interface TagMapper {
    @Select("select * from tag where tagname like '%${tagname}%'")
    List<Tag> findAllTag(String tagname );

    @Select("select work.workid,work.workname,work.`work`,work.cover,work.create_date,user.uname,tag.tagname from workinfo work\n" +
            "join userinfo user on work.uid = user.uid\n" +
            "JOIN tag ON work.tagid = tag.tagid\n" +
            "where work.worksort = '乐曲' and tag.tagid=#{tagid} and work.state = '审核通过'")
    List<voWorkUser> findMusicByTagID(Integer tagid);

}
