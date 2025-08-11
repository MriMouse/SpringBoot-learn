package com.xys.service.impl;

import com.xys.mapper.ShoeImgMapper;
import com.xys.pojo.ShoeImg;
import com.xys.service.ShoeImgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShoeImgServiceImpl implements ShoeImgService {
    @Autowired
    private ShoeImgMapper shoeImgMapper;

    @Override
    public List<ShoeImg> getImagesByShoeId(Integer shoeId) {
        return shoeImgMapper.getImagesByShoeId(shoeId);
    }

    @Override
    public ShoeImg getImageById(Integer imgId) {
        return shoeImgMapper.getImageById(imgId);
    }

    @Override
    public boolean insertImage(ShoeImg shoeImg) {
        return shoeImgMapper.insertImage(shoeImg) > 0;
    }

    @Override
    public boolean insertImages(List<ShoeImg> images) {
        if (images == null || images.isEmpty()) {
            return true; // 空列表视为成功
        }
        return shoeImgMapper.insertImages(images) > 0;
    }

    @Override
    public boolean deleteImageById(Integer imgId) {
        return shoeImgMapper.deleteImageById(imgId) > 0;
    }

    @Override
    public boolean deleteImagesByShoeId(Integer shoeId) {
        return shoeImgMapper.deleteImagesByShoeId(shoeId) > 0;
    }

    @Override
    public boolean updateImagePath(Integer imgId, String imagePath) {
        return shoeImgMapper.updateImagePath(imgId, imagePath) > 0;
    }

    @Override
    public List<ShoeImg> getAllImages() {
        return shoeImgMapper.getAllImages();
    }
}
