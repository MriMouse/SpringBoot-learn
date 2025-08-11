package com.xys.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xys.mapper.ColorMapper;
import com.xys.pojo.Color;
import com.xys.service.ColorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColorServiceImpl implements ColorService {

    @Autowired
    private ColorMapper colorMapper;

    @Override
    public List<Color> getAll() {
        return colorMapper.selectAll();
    }

    @Override
    public Boolean insertColor(String colorName, String colorValue, String colorRemark) {
        try {
            Color color = new Color();
            color.setColorName(colorName);
            color.setColorValue(colorValue);
            color.setColorRemark(colorRemark);
            color.setColorDisabled(false);
            int result = colorMapper.insert(color);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean deleteColor(Integer colorId) {
        try {
            int result = colorMapper.deleteByPrimaryKey(colorId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean updateColor(Integer colorId, String colorName, String colorValue, String colorRemark, Boolean colorDisabled) {
        try {
            Color color = new Color();
            color.setColorId(colorId);

            // 如果参数不为null，则设置对应的值
            if (colorName != null) {
                color.setColorName(colorName);
            }
            if (colorValue != null) {
                color.setColorValue(colorValue);
            }
            if (colorRemark != null) {
                color.setColorRemark(colorRemark);
            }
            if (colorDisabled != null) {
                color.setColorDisabled(colorDisabled);
            }

            int result = colorMapper.updateByPrimaryKeySelective(color);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public PageInfo<Color> getPage(Integer pageNum, Integer pageSize) {
        try {
            PageHelper.startPage(pageNum, pageSize);
            List<Color> colors = colorMapper.selectAll();
            return new PageInfo<>(colors);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Color getById(Integer colorId) {
        try {
            return colorMapper.selectByPrimaryKey(colorId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Boolean toggleStatus(Integer colorId) {
        try {
            Color color = colorMapper.selectByPrimaryKey(colorId);
            if (color != null) {
                color.setColorDisabled(!color.getColorDisabled());
                int result = colorMapper.updateByPrimaryKey(color);
                return result > 0;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
