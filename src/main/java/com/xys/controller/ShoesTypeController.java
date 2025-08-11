package com.xys.controller;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.ShoesType;
import com.xys.service.ShoesTypeService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "鞋型相关接口")
@RequestMapping("/shoesType")
@RestController
public class ShoesTypeController {

    @Autowired
    private ShoesTypeService shoesTypeService;

    /**
     * 获取所有鞋型
     *
     * @return
     */
    @PostMapping("/getAll")
    @ApiOperation("获取所有鞋型")
    public ResponseResult<List<ShoesType>> getAll() {
        List<ShoesType> shoesTypes = shoesTypeService.getAll();
        if (shoesTypes.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取所有鞋型成功", shoesTypes);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取所有鞋型失败");
        }
    }

    /**
     * 插入鞋型
     *
     * @param shoesTypeName
     * @param shoesTypeRemark
     * @return
     */
    @PostMapping("/insertShoesType")
    @ApiOperation("插入鞋型")
    public ResponseResult<Boolean> insertShoesType(
            @RequestParam("shoesTypeName") String shoesTypeName,
            @RequestParam(value = "shoesTypeRemark", required = false) String shoesTypeRemark) {

        Boolean result = shoesTypeService.insertShoesType(shoesTypeName, shoesTypeRemark);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "插入鞋型成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "插入鞋型失败");
        }
    }

    /**
     * 删除鞋型
     *
     * @param shoesTypeId
     * @return
     */
    @PostMapping("/deleteShoesType")
    @ApiOperation("删除鞋型")
    public ResponseResult<Boolean> deleteShoesType(@RequestParam("shoesTypeId") Integer shoesTypeId) {
        Boolean result = shoesTypeService.deleteShoesType(shoesTypeId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "删除鞋型成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "删除鞋型失败");
        }
    }

    /**
     * 更新鞋型
     *
     * @param shoesTypeId
     * @param shoesTypeName
     * @param shoesTypeRemark
     * @param shoesTypeDisabled
     * @return
     */
    @PostMapping("/updateShoesType")
    @ApiOperation("更新鞋型")
    public ResponseResult<Boolean> updateShoesType(
            @RequestParam("shoesTypeId") Integer shoesTypeId,
            @RequestParam(value = "shoesTypeName", required = false) String shoesTypeName,
            @RequestParam(value = "shoesTypeRemark", required = false) String shoesTypeRemark,
            @RequestParam(value = "shoesTypeDisabled", required = false) Boolean shoesTypeDisabled) {

        Boolean result = shoesTypeService.updateShoesType(shoesTypeId, shoesTypeName, shoesTypeRemark, shoesTypeDisabled);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "更新鞋型成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "更新鞋型失败");
        }
    }

    /**
     * 分页获取鞋型
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    @PostMapping("/getPage")
    @ApiOperation("分页获取鞋型")
    public ResponseResult<PageInfo<ShoesType>> getPage(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        PageInfo<ShoesType> pageResult = shoesTypeService.getPage(pageNum, pageSize);
        if (pageResult != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "分页获取鞋型成功", pageResult);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "分页获取鞋型失败");
        }
    }

    /**
     * 根据ID获取鞋型
     *
     * @param shoesTypeId
     * @return
     */
    @PostMapping("/getById")
    @ApiOperation("根据ID获取鞋型")
    public ResponseResult<ShoesType> getById(@RequestParam("shoesTypeId") Integer shoesTypeId) {
        ShoesType shoesType = shoesTypeService.getById(shoesTypeId);
        if (shoesType != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取鞋型成功", shoesType);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取鞋型失败");
        }
    }

    /**
     * 启用/禁用鞋型
     *
     * @param shoesTypeId
     * @return
     */
    @PostMapping("/toggleStatus")
    @ApiOperation("启用/禁用鞋型")
    public ResponseResult<Boolean> toggleStatus(
            @RequestParam("shoesTypeId") Integer shoesTypeId) {

        Boolean result = shoesTypeService.toggleStatus(shoesTypeId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "操作成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "操作失败");
        }
    }
}
