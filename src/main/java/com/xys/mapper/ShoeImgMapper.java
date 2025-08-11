package com.xys.mapper;

import com.xys.pojo.ShoeImg;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 鞋子图片Mapper接口
 */
@Mapper
public interface ShoeImgMapper {

    /**
     * 根据鞋子ID获取图片列表
     *
     * @param shoeId 鞋子ID
     * @return 图片列表
     */
    List<ShoeImg> getImagesByShoeId(@Param("shoeId") Integer shoeId);

    /**
     * 根据图片ID获取图片
     *
     * @param imgId 图片ID
     * @return 图片信息
     */
    ShoeImg getImageById(@Param("imgId") Integer imgId);

    /**
     * 插入鞋子图片
     *
     * @param shoeImg 图片信息
     * @return 影响行数
     */
    int insertImage(ShoeImg shoeImg);

    /**
     * 批量插入鞋子图片
     *
     * @param images 图片列表
     * @return 影响行数
     */
    int insertImages(@Param("images") List<ShoeImg> images);

    /**
     * 删除指定图片
     *
     * @param imgId 图片ID
     * @return 影响行数
     */
    int deleteImageById(@Param("imgId") Integer imgId);

    /**
     * 删除指定鞋子的所有图片
     *
     * @param shoeId 鞋子ID
     * @return 影响行数
     */
    int deleteImagesByShoeId(@Param("shoeId") Integer shoeId);

    /**
     * 更新图片路径
     *
     * @param imgId     图片ID
     * @param imagePath 新图片路径
     * @return 影响行数
     */
    int updateImagePath(@Param("imgId") Integer imgId, @Param("imagePath") String imagePath);

    /**
     * 获取所有图片
     *
     * @return 所有图片列表
     */
    List<ShoeImg> getAllImages();
}
