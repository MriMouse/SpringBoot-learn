package com.xys.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xys.mapper.ShoeMapper;
import com.xys.pojo.*;
import com.xys.service.ShoeImgService;
import com.xys.service.ShoeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ShoeServiceImpl implements ShoeService {

    @Autowired
    private ShoeMapper shoeMapper;

    @Autowired
    private ShoeImgService shoeImgService;

    @Override
    public List<Shoe> getAll() {
        return shoeMapper.selectAll();
    }

    @Override
    public Boolean insertShoe(Integer typeId, Integer brandId, Integer colorId, String serialNumber,
                              String name, BigDecimal price, BigDecimal discountPrice, LocalDate launchDate,
                              String origin, String description, Integer salesVolume, Integer points, List<String> imageUrls) {
        try {
            Shoe shoe = new Shoe();
            ShoesType shoesType = new ShoesType();
            shoesType.setTypeId(typeId);
            shoe.setShoesType(shoesType);
            Brand brand = new Brand();
            brand.setBrandId(brandId);
            shoe.setBrand(brand);
            Color color = new Color();
            color.setColorId(colorId);
            shoe.setColor(color);
            shoe.setSerialNumber(serialNumber);
            shoe.setName(name);
            shoe.setPrice(price);
            shoe.setDiscountPrice(discountPrice);
            shoe.setLaunchDate(launchDate);
            shoe.setOrigin(origin);
            shoe.setDescription(description);
            shoe.setSalesVolume(salesVolume != null ? salesVolume : 0);
            shoe.setPoints(points != null ? points : 0);
            shoe.setShoeDisabled(false);
            int result = shoeMapper.insert(shoe);
            if (result > 0 && imageUrls != null && !imageUrls.isEmpty()) {
                // 插入图片记录
                List<ShoeImg> imgList = new java.util.ArrayList<>();
                for (String url : imageUrls) {
                    imgList.add(new ShoeImg(shoe.getShoeId(), url));
                }
                shoeImgService.insertImages(imgList);
            }
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean deleteShoe(Integer shoeId) {
        try {
            // 删除所有图片记录
            shoeImgService.deleteImagesByShoeId(shoeId);
            int result = shoeMapper.deleteByPrimaryKey(shoeId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean updateShoe(Integer shoeId, Integer typeId, Integer brandId, Integer colorId,
                              String serialNumber, String name, BigDecimal price, BigDecimal discountPrice,
                              LocalDate launchDate, String origin, String description,
                              Integer salesVolume, Integer points, Boolean shoeDisabled, List<String> imageUrls) {
        try {
            Shoe existingShoe = shoeMapper.selectByPrimaryKey(shoeId);
            if (existingShoe == null) {
                return false;
            }
            existingShoe.setShoeId(shoeId);
            if (typeId != null) {
                ShoesType shoesType = new ShoesType();
                shoesType.setTypeId(typeId);
                existingShoe.setShoesType(shoesType);
            }
            if (brandId != null) {
                Brand brand = new Brand();
                brand.setBrandId(brandId);
                existingShoe.setBrand(brand);
            }
            if (colorId != null) {
                Color color = new Color();
                color.setColorId(colorId);
                existingShoe.setColor(color);
            }
            if (serialNumber != null) {
                existingShoe.setSerialNumber(serialNumber);
            }
            if (name != null) {
                existingShoe.setName(name);
            }
            if (price != null) {
                existingShoe.setPrice(price);
            }
            if (discountPrice != null) {
                existingShoe.setDiscountPrice(discountPrice);
            }
            if (launchDate != null) {
                existingShoe.setLaunchDate(launchDate);
            }
            if (origin != null) {
                existingShoe.setOrigin(origin);
            }
            if (description != null) {
                existingShoe.setDescription(description);
            }
            if (salesVolume != null) {
                existingShoe.setSalesVolume(salesVolume);
            }
            if (points != null) {
                existingShoe.setPoints(points);
            }
            if (shoeDisabled != null) {
                existingShoe.setShoeDisabled(shoeDisabled);
            }
            int result = shoeMapper.updateByPrimaryKey(existingShoe);
            if (result > 0 && imageUrls != null) {
                // 先删除原有图片记录，再插入新图片记录
                shoeImgService.deleteImagesByShoeId(shoeId);
                List<ShoeImg> imgList = new java.util.ArrayList<>();
                for (String url : imageUrls) {
                    imgList.add(new ShoeImg(shoeId, url));
                }
                shoeImgService.insertImages(imgList);
            }
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public PageInfo<Shoe> getPage(Integer pageNum, Integer pageSize) {
        try {
            PageHelper.startPage(pageNum, pageSize);
            List<Shoe> shoes = shoeMapper.selectAll();
            return new PageInfo<>(shoes);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Shoe getById(Integer shoeId) {
        try {
            return shoeMapper.selectByPrimaryKey(shoeId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Boolean toggleStatus(Integer shoeId) {
        try {
            int result = shoeMapper.updateDisabled(shoeId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Shoe> getByBrandId(Integer brandId) {
        try {
            return shoeMapper.selectByBrandId(brandId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Shoe> getByTypeId(Integer typeId) {
        try {
            return shoeMapper.selectByTypeId(typeId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Shoe> getByColorId(Integer colorId) {
        try {
            return shoeMapper.selectByColorId(colorId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
