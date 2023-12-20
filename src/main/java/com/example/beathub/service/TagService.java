package com.example.beathub.service;
import com.example.beathub.entity.Tag;
import com.example.beathub.entity.UserInfo;
import com.example.beathub.vo.voWorkUser;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface TagService {
    List<Tag> findAllTag(String tagname);
    List<voWorkUser> findMusicByTagID(Integer tagid);
    Integer deleteBYID(Integer tagid);

    Integer updateTag(Tag tag);

    Tag findTagBYID(Integer tagid);

    Integer insertTag(Tag tag);
}
