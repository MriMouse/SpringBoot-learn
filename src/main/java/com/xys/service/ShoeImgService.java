package com.xys.service;

import com.xys.pojo.ShoeImg;

import java.util.List;

public interface ShoeImgService {
    List<ShoeImg> getImagesByShoeId(Integer shoeId);

    ShoeImg getImageById(Integer imgId);

    boolean insertImage(ShoeImg shoeImg);

    boolean insertImages(List<ShoeImg> images);

    boolean deleteImageById(Integer imgId);

    boolean deleteImagesByShoeId(Integer shoeId);

    boolean updateImagePath(Integer imgId, String imagePath);

    List<ShoeImg> getAllImages();
}

