package com.xys.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xys.mapper.ShoesSizeMapper;
import com.xys.pojo.ShoesSize;
import com.xys.service.ShoesSizeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoesSizeServiceImpl implements ShoesSizeService {

    @Autowired
    private ShoesSizeMapper shoesSizeMapper;

    @Override
    public List<ShoesSize> getAll() {
        return shoesSizeMapper.selectAll();
    }

    @Override
    public Boolean insertShoesSize(Integer size, String sizeRemark) {
        try {
            ShoesSize shoesSize = new ShoesSize();
            shoesSize.setSize(size);
            shoesSize.setSizeRemark(sizeRemark);
            shoesSize.setSizeDisabled(0); // 0表示启用，1表示禁用
            int result = shoesSizeMapper.insert(shoesSize);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean deleteShoesSize(Integer sizeId) {
        try {
            int result = shoesSizeMapper.deleteByPrimaryKey(sizeId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean updateShoesSize(Integer sizeId, Integer size, String sizeRemark, Integer sizeDisabled) {
        try {
            ShoesSize shoesSize = new ShoesSize();
            shoesSize.setSizeId(sizeId);

            // 如果参数不为null，则设置对应的值
            if (size != null) {
                shoesSize.setSize(size);
            }
            if (sizeRemark != null) {
                shoesSize.setSizeRemark(sizeRemark);
            }
            if (sizeDisabled != null) {
                shoesSize.setSizeDisabled(sizeDisabled);
            }

            int result = shoesSizeMapper.updateByPrimaryKeySelective(shoesSize);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public PageInfo<ShoesSize> getPage(Integer pageNum, Integer pageSize) {
        try {
            PageHelper.startPage(pageNum, pageSize);
            List<ShoesSize> shoesSizes = shoesSizeMapper.selectAll();
            return new PageInfo<>(shoesSizes);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public ShoesSize getById(Integer sizeId) {
        try {
            return shoesSizeMapper.selectByPrimaryKey(sizeId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Boolean toggleStatus(Integer sizeId) {
        try {
            ShoesSize shoesSize = shoesSizeMapper.selectByPrimaryKey(sizeId);
            if (shoesSize != null) {
                // 切换状态：0变1，1变0
                shoesSize.setSizeDisabled(shoesSize.getSizeDisabled() == 0 ? 1 : 0);
                int result = shoesSizeMapper.updateByPrimaryKey(shoesSize);
                return result > 0;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
