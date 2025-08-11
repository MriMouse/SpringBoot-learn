package com.xys.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xys.mapper.BrandMapper;
import com.xys.pojo.Brand;
import com.xys.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandServiceImpl implements BrandService {

    @Autowired
    private BrandMapper brandMapper;

    @Override
    public List<Brand> getAll() {
        return brandMapper.selectAll();
    }

    @Override
    public Boolean insertBrand(String brandName, String brandRemark) {
        try {
            Brand brand = new Brand();
            brand.setBrandName(brandName);
            brand.setBrandRemark(brandRemark);
            brand.setBrandDisabled(false);
            int result = brandMapper.insert(brand);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean deleteBrand(Integer brandId) {
        try {
            int result = brandMapper.deleteByPrimaryKey(brandId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean updateBrand(Integer brandId, String brandName, String brandRemark, Boolean brandDisabled) {
        try {
            Brand brand = new Brand();
            brand.setBrandId(brandId);
            if (brandName != null) {
                brand.setBrandName(brandName);
            }
            if (brandRemark != null) {
                brand.setBrandRemark(brandRemark);
            }
            if (brandDisabled != null) {
                brand.setBrandDisabled(brandDisabled);
            }
            int result = brandMapper.updateByPrimaryKey(brand);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public PageInfo<Brand> getPage(Integer pageNum, Integer pageSize) {
        try {
            PageHelper.startPage(pageNum, pageSize);
            List<Brand> brands = brandMapper.selectAll();
            return new PageInfo<>(brands);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Brand getById(Integer brandId) {
        try {
            return brandMapper.selectByPrimaryKey(brandId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Boolean toggleStatus(Integer brandId) {
        try {
            int result = brandMapper.updateDisabled(brandId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
