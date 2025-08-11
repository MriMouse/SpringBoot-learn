package com.xys.controller;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.Color;
import com.xys.service.ColorService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "颜色相关接口")
@RequestMapping("/color")
@RestController
public class ColorController {

    @Autowired
    private ColorService colorService;

    /**
     * 获取所有颜色
     *
     * @return
     */
    @PostMapping("/getAll")
    @ApiOperation("获取所有颜色")
    public ResponseResult<List<Color>> getAll() {
        List<Color> colors = colorService.getAll();
        if (colors.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取所有颜色成功", colors);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取所有颜色失败");
        }
    }

    /**
     * 插入颜色
     *
     * @param colorName
     * @param colorValue
     * @param colorRemark
     * @return
     */
    @PostMapping("/insertColor")
    @ApiOperation("插入颜色")
    public ResponseResult<Boolean> insertColor(
            @RequestParam("colorName") String colorName,
            @RequestParam(value = "colorValue", required = false) String colorValue,
            @RequestParam(value = "colorRemark", required = false) String colorRemark) {

        Boolean result = colorService.insertColor(colorName, colorValue, colorRemark);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "插入颜色成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "插入颜色失败");
        }
    }

    /**
     * 删除颜色
     *
     * @param colorId
     * @return
     */
    @PostMapping("/deleteColor")
    @ApiOperation("删除颜色")
    public ResponseResult<Boolean> deleteColor(@RequestParam("colorId") Integer colorId) {
        Boolean result = colorService.deleteColor(colorId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "删除颜色成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "删除颜色失败");
        }
    }

    /**
     * 更新颜色
     *
     * @param colorId
     * @param colorName
     * @param colorValue
     * @param colorRemark
     * @param colorDisabled
     * @return
     */
    @PostMapping("/updateColor")
    @ApiOperation("更新颜色")
    public ResponseResult<Boolean> updateColor(
            @RequestParam("colorId") Integer colorId,
            @RequestParam(value = "colorName", required = false) String colorName,
            @RequestParam(value = "colorValue", required = false) String colorValue,
            @RequestParam(value = "colorRemark", required = false) String colorRemark,
            @RequestParam(value = "colorDisabled", required = false) Boolean colorDisabled) {

        Boolean result = colorService.updateColor(colorId, colorName, colorValue, colorRemark, colorDisabled);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "更新颜色成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "更新颜色失败");
        }
    }

    /**
     * 分页获取颜色
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    @PostMapping("/getPage")
    @ApiOperation("分页获取颜色")
    public ResponseResult<PageInfo<Color>> getPage(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        PageInfo<Color> pageResult = colorService.getPage(pageNum, pageSize);
        if (pageResult != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "分页获取颜色成功", pageResult);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "分页获取颜色失败");
        }
    }

    /**
     * 根据ID获取颜色
     *
     * @param colorId
     * @return
     */
    @PostMapping("/getById")
    @ApiOperation("根据ID获取颜色")
    public ResponseResult<Color> getById(@RequestParam("colorId") Integer colorId) {
        Color color = colorService.getById(colorId);
        if (color != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取颜色成功", color);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取颜色失败");
        }
    }

    /**
     * 启用/禁用颜色
     *
     * @param colorId
     * @return
     */
    @PostMapping("/toggleStatus")
    @ApiOperation("启用/禁用颜色")
    public ResponseResult<Boolean> toggleStatus(
            @RequestParam("colorId") Integer colorId) {
        Boolean result = colorService.toggleStatus(colorId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "切换颜色状态成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "切换颜色状态失败");
        }
    }
}
