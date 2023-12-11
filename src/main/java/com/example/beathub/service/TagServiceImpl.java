package com.example.beathub.service;

import com.example.beathub.entity.Tag;
import com.example.beathub.mapper.TagMapper;
import com.example.beathub.vo.voWorkUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class TagServiceImpl implements TagService{
    @Autowired
    private TagMapper mapper;

    @Override
    public List<Tag> findAllTag(String tagname) {
        return mapper.findAllTag(tagname);
    }

    @Override
    public List<voWorkUser> findMusicByTagID(Integer tagid) {
        return mapper.findMusicByTagID(tagid);
    }
}
