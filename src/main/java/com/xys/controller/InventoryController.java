package com.xys.controller;

import com.xys.pojo.dto.ShoeInventoryDTO;
import com.xys.service.InventoryService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "库存管理相关接口")
@RequestMapping("/inventory")
@RestController
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    /**
     * 获取所有鞋子的库存信息
     *
     * @return 所有鞋子库存信息
     */
    @GetMapping("/getAllShoesInventory")
    @ApiOperation("获取所有鞋子的库存信息")
    public ResponseResult<List<ShoeInventoryDTO>> getAllShoesInventory() {
        List<ShoeInventoryDTO> inventories = inventoryService.getAllShoesInventory();
        if (!inventories.isEmpty()) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取所有鞋子库存信息成功", inventories);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取所有鞋子库存信息失败");
        }
    }

    /**
     * 根据鞋子ID获取库存信息
     *
     * @param shoeId 鞋子ID
     * @return 指定鞋子的库存信息
     */
    @GetMapping("/getInventoryByShoeId/{shoeId}")
    @ApiOperation("根据鞋子ID获取库存信息")
    public ResponseResult<ShoeInventoryDTO> getInventoryByShoeId(@PathVariable("shoeId") Integer shoeId) {
        ShoeInventoryDTO inventory = inventoryService.getInventoryByShoeId(shoeId);
        if (inventory != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取鞋子库存信息成功", inventory);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取鞋子库存信息失败或鞋子不存在");
        }
    }

    /**
     * 查询具体鞋码的库存数量
     *
     * @param shoeId 鞋子ID
     * @param sizeId 尺码ID
     * @return 库存数量
     */
    @GetMapping("/getInventoryNumber")
    @ApiOperation("查询具体鞋码的库存数量")
    public ResponseResult<Integer> getInventoryNumber(
            @RequestParam("shoeId") Integer shoeId,
            @RequestParam("sizeId") Integer sizeId) {
        Integer inventoryNumber = inventoryService.getInventoryNumber(shoeId, sizeId);
        return ResponseResult.success(ResponseResult.SUCCESS, "查询库存数量成功", inventoryNumber);
    }

    /**
     * 更新库存数量
     *
     * @param shoeId          鞋子ID
     * @param sizeId          尺码ID
     * @param inventoryNumber 新的库存数量
     * @return 操作结果
     */
    @PostMapping("/updateInventoryNumber")
    @ApiOperation("更新库存数量")
    public ResponseResult<Boolean> updateInventoryNumber(
            @RequestParam("shoeId") Integer shoeId,
            @RequestParam("sizeId") Integer sizeId,
            @RequestParam("inventoryNumber") Integer inventoryNumber) {
        Boolean result = inventoryService.updateInventoryNumber(shoeId, sizeId, inventoryNumber);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "更新库存数量成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "更新库存数量失败");
        }
    }

    /**
     * 减少库存（用于销售）
     *
     * @param shoeId   鞋子ID
     * @param sizeId   尺码ID
     * @param quantity 减少的数量
     * @return 操作结果
     */
    @PostMapping("/decreaseInventory")
    @ApiOperation("减少库存数量")
    public ResponseResult<Boolean> decreaseInventory(
            @RequestParam("shoeId") Integer shoeId,
            @RequestParam("sizeId") Integer sizeId,
            @RequestParam("quantity") Integer quantity) {
        Boolean result = inventoryService.decreaseInventory(shoeId, sizeId, quantity);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "减少库存成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "减少库存失败，可能是库存不足");
        }
    }

    /**
     * 增加库存（用于补货）
     *
     * @param shoeId   鞋子ID
     * @param sizeId   尺码ID
     * @param quantity 增加的数量
     * @return 操作结果
     */
    @PostMapping("/increaseInventory")
    @ApiOperation("增加库存数量")
    public ResponseResult<Boolean> increaseInventory(
            @RequestParam("shoeId") Integer shoeId,
            @RequestParam("sizeId") Integer sizeId,
            @RequestParam("quantity") Integer quantity) {
        Boolean result = inventoryService.increaseInventory(shoeId, sizeId, quantity);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "增加库存成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "增加库存失败");
        }
    }

    /**
     * 检查库存是否充足
     *
     * @param shoeId   鞋子ID
     * @param sizeId   尺码ID
     * @param quantity 需要的数量
     * @return 是否充足
     */
    @GetMapping("/checkInventorySufficient")
    @ApiOperation("检查库存是否充足")
    public ResponseResult<Boolean> checkInventorySufficient(
            @RequestParam("shoeId") Integer shoeId,
            @RequestParam("sizeId") Integer sizeId,
            @RequestParam("quantity") Integer quantity) {
        Boolean sufficient = inventoryService.checkInventorySufficient(shoeId, sizeId, quantity);
        return ResponseResult.success(ResponseResult.SUCCESS, "检查库存充足性成功", sufficient);
    }

    /**
     * 添加新的库存记录
     *
     * @param shoeId          鞋子ID
     * @param sizeId          尺码ID
     * @param inventoryNumber 初始库存数量
     * @return 操作结果
     */
    @PostMapping("/addNewInventory")
    @ApiOperation("添加新的库存记录")
    public ResponseResult<Boolean> addNewInventory(
            @RequestParam("shoeId") Integer shoeId,
            @RequestParam("sizeId") Integer sizeId,
            @RequestParam("inventoryNumber") Integer inventoryNumber) {

        // 参数验证
        if (inventoryNumber < 0) {
            return ResponseResult.failure(ResponseResult.FAILED, "库存数量不能为负数");
        }

        Boolean result = inventoryService.addNewInventory(shoeId, sizeId, inventoryNumber);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "添加新库存记录成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "添加新库存记录失败，该鞋子和尺码的库存记录可能已存在");
        }
    }
}
