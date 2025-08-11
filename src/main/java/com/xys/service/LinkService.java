package com.xys.service;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.link;

import java.util.List;

public interface LinkService {
    List<link> getAll();

    Boolean insertLink(String name, String url, String img, String remark);

    Boolean deleteLink(String name);

    Boolean updateLink(Integer id, String name, String url, String img, String remark);

    PageInfo<link> getPage(int page, int size);
}
