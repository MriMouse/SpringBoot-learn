package com.xys.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xys.mapper.AdvertisementMapper;
import com.xys.pojo.Advertisement;
import com.xys.service.AdvertisementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdvertisementServiceImpl implements AdvertisementService {
    @Autowired
    private AdvertisementMapper advertisementMapper;

    @Override
    public List<Advertisement> getAll() {
        return advertisementMapper.getAll();
    }

    @Override
    public Boolean insertAdvertisement(String companyName, java.math.BigDecimal fee, java.util.Date periodDate, String url, String img) {
        Advertisement advertisement = new Advertisement();
        advertisement.setCompanyName(companyName);
        advertisement.setFee(fee);
        advertisement.setPeriodDate(periodDate);
        advertisement.setUrl(url);
        advertisement.setImg(img);
        return advertisementMapper.insertLink(advertisement) > 0;
    }

    @Override
    public Boolean deleteAdvertisement(String companyName) {
        return advertisementMapper.deleteLink(companyName) > 0;
    }

    @Override
    public Boolean updateAdvertisement(Integer id, String companyName, java.math.BigDecimal fee, java.util.Date periodDate, String img, String url) {
        Advertisement advertisement = new Advertisement();
        advertisement.setId(id);
        advertisement.setCompanyName(companyName);
        advertisement.setFee(fee);
        advertisement.setPeriodDate(periodDate);
        advertisement.setImg(img);
        advertisement.setUrl(url);
        return advertisementMapper.updateLink(advertisement) > 0;
    }

    @Override
    public PageInfo<Advertisement> getPage(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Advertisement> advertisements = advertisementMapper.getAll();
        return new PageInfo<>(advertisements);
    }
}
