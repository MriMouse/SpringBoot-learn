package com.xys.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xys.mapper.ShoesTypeMapper;
import com.xys.pojo.ShoesType;
import com.xys.service.ShoesTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoesTypeServiceImpl implements ShoesTypeService {

    @Autowired
    private ShoesTypeMapper shoesTypeMapper;

    @Override
    public List<ShoesType> getAll() {
        return shoesTypeMapper.selectAll();
    }

    @Override
    public Boolean insertShoesType(String shoesTypeName, String shoesTypeRemark) {
        try {
            ShoesType shoesType = new ShoesType();
            shoesType.setTypeName(shoesTypeName);
            shoesType.setTypeRemark(shoesTypeRemark);
            shoesType.setTypeDisabled(false);
            int result = shoesTypeMapper.insert(shoesType);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean deleteShoesType(Integer shoesTypeId) {
        try {
            int result = shoesTypeMapper.deleteByPrimaryKey(shoesTypeId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean updateShoesType(Integer shoesTypeId, String shoesTypeName, String shoesTypeRemark, Boolean shoesTypeDisabled) {
        try {
            ShoesType shoesType = new ShoesType();
            shoesType.setTypeId(shoesTypeId);
            if (shoesTypeName != null) {
                shoesType.setTypeName(shoesTypeName);
            }
            if (shoesTypeRemark != null) {
                shoesType.setTypeRemark(shoesTypeRemark);
            }
            if (shoesTypeDisabled != null) {
                shoesType.setTypeDisabled(shoesTypeDisabled);
            }
            int result = shoesTypeMapper.updateByPrimaryKey(shoesType);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public PageInfo<ShoesType> getPage(Integer pageNum, Integer pageSize) {
        try {
            PageHelper.startPage(pageNum, pageSize);
            List<ShoesType> shoesTypes = shoesTypeMapper.selectAll();
            return new PageInfo<>(shoesTypes);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public ShoesType getById(Integer shoesTypeId) {
        try {
            return shoesTypeMapper.selectByPrimaryKey(shoesTypeId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Boolean toggleStatus(Integer shoesTypeId) {
        try {
            int result = shoesTypeMapper.updateDisabled(shoesTypeId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
