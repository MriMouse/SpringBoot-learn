package com.xys.service.impl;

import com.xys.mapper.InventoryMapper;
import com.xys.pojo.Inventory;
import com.xys.pojo.dto.ShoeInventoryDTO;
import com.xys.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryMapper inventoryMapper;

    @Override
    public ShoeInventoryDTO getInventoryByShoeId(Integer shoeId) {
        try {
            if (shoeId == null) {
                System.out.println("获取库存失败：鞋子ID不能为空");
                return null;
            }

            List<Inventory> inventories = inventoryMapper.selectByShoeId(shoeId);
            if (inventories.isEmpty()) {
                System.out.println("未找到鞋子ID为 " + shoeId + " 的库存信息");
                return null;
            }

            // 获取鞋子基本信息
            Inventory firstInventory = inventories.get(0);
            if (firstInventory.getShoe() == null) {
                System.out.println("警告：鞋子信息为空，鞋子ID: " + shoeId);
                return null;
            }

            String shoeName = firstInventory.getShoe().getName();
            String serialNumber = firstInventory.getShoe().getSerialNumber();

            // 构建尺码库存列表
            List<ShoeInventoryDTO.SizeInventoryDTO> sizeInventories = inventories.stream()
                    .filter(inv -> inv.getShoesSize() != null) // 过滤掉尺码信息为空的记录
                    .map(inv -> new ShoeInventoryDTO.SizeInventoryDTO(
                            inv.getSizeId(),
                            inv.getShoesSize().getSize(),
                            inv.getInventoryNumber()))
                    .collect(Collectors.toList());

            return new ShoeInventoryDTO(shoeId, shoeName, serialNumber, sizeInventories);
        } catch (Exception e) {
            System.err.println("获取鞋子库存信息时发生错误，鞋子ID: " + shoeId);
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<ShoeInventoryDTO> getAllShoesInventory() {
        try {
            List<Inventory> allInventories = inventoryMapper.selectAllWithDetails();

            if (allInventories.isEmpty()) {
                System.out.println("数据库中没有库存信息");
                return new ArrayList<>();
            }

            // 按鞋子ID分组
            Map<Integer, List<Inventory>> groupedByShoe = allInventories.stream()
                    .filter(inv -> inv.getShoe() != null) // 过滤掉鞋子信息为空的记录
                    .collect(Collectors.groupingBy(
                            Inventory::getShoeId,
                            LinkedHashMap::new,
                            Collectors.toList()
                    ));

            List<ShoeInventoryDTO> result = new ArrayList<>();

            for (Map.Entry<Integer, List<Inventory>> entry : groupedByShoe.entrySet()) {
                Integer shoeId = entry.getKey();
                List<Inventory> inventories = entry.getValue();

                if (!inventories.isEmpty()) {
                    Inventory firstInventory = inventories.get(0);
                    String shoeName = firstInventory.getShoe().getName();
                    String serialNumber = firstInventory.getShoe().getSerialNumber();

                    List<ShoeInventoryDTO.SizeInventoryDTO> sizeInventories = inventories.stream()
                            .filter(inv -> inv.getShoesSize() != null) // 过滤掉尺码信息为空的记录
                            .map(inv -> new ShoeInventoryDTO.SizeInventoryDTO(
                                    inv.getSizeId(),
                                    inv.getShoesSize().getSize(),
                                    inv.getInventoryNumber()))
                            .collect(Collectors.toList());

                    result.add(new ShoeInventoryDTO(shoeId, shoeName, serialNumber, sizeInventories));
                }
            }

            System.out.println("成功获取 " + result.size() + " 个鞋子的库存信息");
            return result;
        } catch (Exception e) {
            System.err.println("获取所有鞋子库存信息时发生错误");
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public Integer getInventoryNumber(Integer shoeId, Integer sizeId) {
        try {
            if (shoeId == null || sizeId == null) {
                System.out.println("查询库存数量失败：鞋子ID和尺码ID不能为空");
                return 0;
            }

            Inventory inventory = inventoryMapper.selectByShoeIdAndSizeId(shoeId, sizeId);
            Integer result = inventory != null ? inventory.getInventoryNumber() : 0;
            System.out.println("鞋子ID: " + shoeId + ", 尺码ID: " + sizeId + ", 库存数量: " + result);
            return result;
        } catch (Exception e) {
            System.err.println("查询库存数量时发生错误，鞋子ID: " + shoeId + ", 尺码ID: " + sizeId);
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    @Transactional
    public Boolean updateInventoryNumber(Integer shoeId, Integer sizeId, Integer inventoryNumber) {
        try {
            Inventory inventory = new Inventory();
            inventory.setShoeId(shoeId);
            inventory.setSizeId(sizeId);
            inventory.setInventoryNumber(inventoryNumber);

            int result = inventoryMapper.updateInventoryNumber(inventory);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    @Transactional
    public Boolean decreaseInventory(Integer shoeId, Integer sizeId, Integer quantity) {
        try {
            // 先检查当前库存
            Integer currentInventory = getInventoryNumber(shoeId, sizeId);
            if (currentInventory < quantity) {
                return false; // 库存不足
            }

            Integer newInventory = currentInventory - quantity;
            return updateInventoryNumber(shoeId, sizeId, newInventory);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    @Transactional
    public Boolean increaseInventory(Integer shoeId, Integer sizeId, Integer quantity) {
        try {
            Integer currentInventory = getInventoryNumber(shoeId, sizeId);
            Integer newInventory = currentInventory + quantity;
            return updateInventoryNumber(shoeId, sizeId, newInventory);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean checkInventorySufficient(Integer shoeId, Integer sizeId, Integer quantity) {
        try {
            Integer currentInventory = getInventoryNumber(shoeId, sizeId);
            return currentInventory >= quantity;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    @Transactional
    public Boolean addNewInventory(Integer shoeId, Integer sizeId, Integer inventoryNumber) {
        try {
            // 先检查是否已经存在该库存记录
            Inventory existingInventory = inventoryMapper.selectByShoeIdAndSizeId(shoeId, sizeId);
            if (existingInventory != null) {
                // 如果已经存在，返回false表示无法添加新记录
                return false;
            }

            // 创建新的库存记录
            Inventory newInventory = new Inventory();
            newInventory.setShoeId(shoeId);
            newInventory.setSizeId(sizeId);
            newInventory.setInventoryNumber(inventoryNumber);

            int result = inventoryMapper.insert(newInventory);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
