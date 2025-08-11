package com.xys.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xys.mapper.LinkMapper;
import com.xys.pojo.link;
import com.xys.service.LinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LinkServiceImpl implements LinkService {

    @Autowired
    private LinkMapper linkMapper;

    @Override
    public List<link> getAll() {
        return linkMapper.getAll();
    }

    @Override
    public Boolean insertLink(String name, String url, String img, String remark) {
        link link = new link();
        link.setName(name);
        link.setUrl(url);
        link.setImg(img);
        link.setRemark(remark);
        return linkMapper.insertLink(link) > 0;
    }

    @Override
    public Boolean updateLink(Integer id, String name, String url, String img, String remark) {
        link link = new link();
        link.setId(id);
        link.setName(name);
        link.setUrl(url);
        link.setImg(img);
        link.setRemark(remark);
        return linkMapper.updateLink(link) > 0;
    }

    @Override
    public Boolean deleteLink(String name) {
        return linkMapper.deleteLink(name) > 0;
    }

    @Override
    public PageInfo<link> getPage(int page, int size) {
        PageHelper.startPage(page, size);
        List<link> links = linkMapper.getAll();
        return new PageInfo<>(links);
    }

}
