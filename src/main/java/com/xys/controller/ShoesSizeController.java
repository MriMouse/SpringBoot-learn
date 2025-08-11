package com.xys.controller;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.ShoesSize;
import com.xys.service.ShoesSizeService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "鞋码相关接口")
@RequestMapping("/shoesSize")
@RestController
public class ShoesSizeController {

    @Autowired
    private ShoesSizeService shoesSizeService;

    /**
     * 获取所有鞋码
     *
     * @return
     */
    @PostMapping("/getAll")
    @ApiOperation("获取所有鞋码")
    public ResponseResult<List<ShoesSize>> getAll() {
        List<ShoesSize> shoesSizes = shoesSizeService.getAll();
        if (shoesSizes.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取所有鞋码成功", shoesSizes);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取所有鞋码失败");
        }
    }

    /**
     * 插入鞋码
     *
     * @param size
     * @param sizeRemark
     * @return
     */
    @PostMapping("/insertShoesSize")
    @ApiOperation("插入鞋码")
    public ResponseResult<Boolean> insertShoesSize(
            @RequestParam("size") Integer size,
            @RequestParam(value = "sizeRemark", required = false) String sizeRemark) {

        Boolean result = shoesSizeService.insertShoesSize(size, sizeRemark);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "插入鞋码成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "插入鞋码失败");
        }
    }

    /**
     * 删除鞋码
     *
     * @param sizeId
     * @return
     */
    @PostMapping("/deleteShoesSize")
    @ApiOperation("删除鞋码")
    public ResponseResult<Boolean> deleteShoesSize(@RequestParam("sizeId") Integer sizeId) {
        Boolean result = shoesSizeService.deleteShoesSize(sizeId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "删除鞋码成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "删除鞋码失败");
        }
    }

    /**
     * 更新鞋码
     *
     * @param sizeId
     * @param size
     * @param sizeRemark
     * @param sizeDisabled
     * @return
     */
    @PostMapping("/updateShoesSize")
    @ApiOperation("更新鞋码")
    public ResponseResult<Boolean> updateShoesSize(
            @RequestParam("sizeId") Integer sizeId,
            @RequestParam(value = "size", required = false) Integer size,
            @RequestParam(value = "sizeRemark", required = false) String sizeRemark,
            @RequestParam(value = "sizeDisabled", required = false) Integer sizeDisabled) {

        Boolean result = shoesSizeService.updateShoesSize(sizeId, size, sizeRemark, sizeDisabled);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "更新鞋码成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "更新鞋码失败");
        }
    }

    /**
     * 分页获取鞋码
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    @PostMapping("/getPage")
    @ApiOperation("分页获取鞋码")
    public ResponseResult<PageInfo<ShoesSize>> getPage(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        PageInfo<ShoesSize> pageResult = shoesSizeService.getPage(pageNum, pageSize);
        if (pageResult != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "分页获取鞋码成功", pageResult);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "分页获取鞋码失败");
        }
    }

    /**
     * 根据ID获取鞋码
     *
     * @param sizeId
     * @return
     */
    @PostMapping("/getById")
    @ApiOperation("根据ID获取鞋码")
    public ResponseResult<ShoesSize> getById(@RequestParam("sizeId") Integer sizeId) {
        ShoesSize shoesSize = shoesSizeService.getById(sizeId);
        if (shoesSize != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取鞋码成功", shoesSize);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取鞋码失败");
        }
    }

    /**
     * 启用/禁用鞋码
     *
     * @param sizeId
     * @return
     */
    @PostMapping("/toggleStatus")
    @ApiOperation("启用/禁用鞋码")
    public ResponseResult<Boolean> toggleStatus(
            @RequestParam("sizeId") Integer sizeId) {
        Boolean result = shoesSizeService.toggleStatus(sizeId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "切换鞋码状态成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "切换鞋码状态失败");
        }
    }
}
