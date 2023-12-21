package com.example.beathub.service;

import com.example.beathub.entity.Tag;
import com.example.beathub.entity.UserInfo;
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

    @Override
    public Integer deleteBYID(Integer tagid){
        return mapper.deleteBYID(tagid);
    }

    @Override
    public Integer updateTag(Tag tag) {
        return mapper.updateTag(tag);
    }

    @Override
    public Tag findTagBYID(Integer tagid) {
        Tag tag = mapper.findTagBYID(tagid);
        return tag;
    }

    @Override
    public Integer insertTag(Tag tag) {
        return mapper.insertTag(tag);
    }
}
