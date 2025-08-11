package com.xys.service;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.Advertisement;

import java.util.List;

public interface AdvertisementService {
    public List<Advertisement> getAll();

    public Boolean insertAdvertisement(String companyName, java.math.BigDecimal fee, java.util.Date periodDate, String img, String url);

    public Boolean deleteAdvertisement(String companyName);

    public Boolean updateAdvertisement(Integer id, String companyName, java.math.BigDecimal fee, java.util.Date periodDate, String img, String url);

    public PageInfo<Advertisement> getPage(int pageNum, int pageSize);

}
