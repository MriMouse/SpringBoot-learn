package com.xys.controller;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.Brand;
import com.xys.service.BrandService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "品牌相关接口")
@RequestMapping("/brand")
@RestController
public class BrandController {

    @Autowired
    private BrandService brandService;

    /**
     * 获取所有品牌
     *
     * @return
     */
    @PostMapping("/getAll")
    @ApiOperation("获取所有品牌")
    public ResponseResult<List<Brand>> getAll() {
        List<Brand> brands = brandService.getAll();
        if (brands.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取所有品牌成功", brands);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取所有品牌失败");
        }
    }

    /**
     * 插入品牌
     *
     * @param brandName
     * @param brandRemark
     * @return
     */
    @PostMapping("/insertBrand")
    @ApiOperation("插入品牌")
    public ResponseResult<Boolean> insertBrand(
            @RequestParam("brandName") String brandName,
            @RequestParam(value = "brandRemark", required = false) String brandRemark) {

        Boolean result = brandService.insertBrand(brandName, brandRemark);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "插入品牌成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "插入品牌失败");
        }
    }

    /**
     * 删除品牌
     *
     * @param brandId
     * @return
     */
    @PostMapping("/deleteBrand")
    @ApiOperation("删除品牌")
    public ResponseResult<Boolean> deleteBrand(@RequestParam("brandId") Integer brandId) {
        Boolean result = brandService.deleteBrand(brandId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "删除品牌成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "删除品牌失败");
        }
    }

    /**
     * 更新品牌
     *
     * @param brandId
     * @param brandName
     * @param brandRemark
     * @param brandDisabled
     * @return
     */
    @PostMapping("/updateBrand")
    @ApiOperation("更新品牌")
    public ResponseResult<Boolean> updateBrand(
            @RequestParam("brandId") Integer brandId,
            @RequestParam(value = "brandName", required = false) String brandName,
            @RequestParam(value = "brandRemark", required = false) String brandRemark,
            @RequestParam(value = "brandDisabled", required = false) Boolean brandDisabled) {

        Boolean result = brandService.updateBrand(brandId, brandName, brandRemark, brandDisabled);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "更新品牌成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "更新品牌失败");
        }
    }

    /**
     * 分页获取品牌
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    @PostMapping("/getPage")
    @ApiOperation("分页获取品牌")
    public ResponseResult<PageInfo<Brand>> getPage(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        PageInfo<Brand> pageResult = brandService.getPage(pageNum, pageSize);
        if (pageResult != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "分页获取品牌成功", pageResult);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "分页获取品牌失败");
        }
    }

    /**
     * 根据ID获取品牌
     *
     * @param brandId
     * @return
     */
    @PostMapping("/getById")
    @ApiOperation("根据ID获取品牌")
    public ResponseResult<Brand> getById(@RequestParam("brandId") Integer brandId) {
        Brand brand = brandService.getById(brandId);
        if (brand != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取品牌成功", brand);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取品牌失败");
        }
    }

    /**
     * 启用/禁用品牌
     *
     * @param brandId
     * @return
     */
    @PostMapping("/toggleStatus")
    @ApiOperation("启用/禁用品牌")
    public ResponseResult<Boolean> toggleStatus(
            @RequestParam("brandId") Integer brandId) {

        Boolean result = brandService.toggleStatus(brandId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "操作成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "操作失败");
        }
    }
}
