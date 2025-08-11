package com.xys.controller;

import com.github.pagehelper.PageInfo;
import com.xys.common.service.UploadService;
import com.xys.pojo.Shoe;
import com.xys.service.ShoeService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Api(tags = "鞋子相关接口")
@RequestMapping("/shoe")
@RestController
public class ShoeController {

    @Autowired
    private ShoeService shoeService;

    @Autowired
    private UploadService uploadService;

    @Value("${file.upload.path}")
    private String uploadPath;

    /**
     * 获取所有鞋子
     *
     * @return
     */
    @PostMapping("/getAll")
    @ApiOperation("获取所有鞋子")
    public ResponseResult<List<Shoe>> getAll() {
        List<Shoe> shoes = shoeService.getAll();
        if (shoes.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取所有鞋子成功", shoes);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取所有鞋子失败");
        }
    }

    /**
     * 插入鞋子
     * 支持批量图片url
     */
    @PostMapping("/insertShoe")
    @ApiOperation("插入鞋子")
    @Transactional
    public ResponseResult<Boolean> insertShoe(
            @RequestParam("typeId") Integer typeId,
            @RequestParam("brandId") Integer brandId,
            @RequestParam("colorId") Integer colorId,
            @RequestParam("serialNumber") String serialNumber,
            @RequestParam("name") String name,
            @RequestParam("price") Double price,
            @RequestParam(value = "discountPrice", required = false) Double discountPrice,
            @RequestParam(value = "launchDate", required = false) String launchDate,
            @RequestParam(value = "origin", required = false) String origin,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "salesVolume", required = false) Integer salesVolume,
            @RequestParam(value = "points", required = false) Integer points,
            @RequestParam(value = "imageUrls", required = false) List<String> imageUrls) {
        BigDecimal priceBigDecimal = new BigDecimal(price.toString());
        BigDecimal discountPriceBigDecimal = discountPrice != null ? new BigDecimal(discountPrice.toString()) : null;
        LocalDate launchLocalDate = null;
        if (launchDate != null && !launchDate.isEmpty()) {
            launchLocalDate = LocalDate.parse(launchDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean result = shoeService.insertShoe(typeId, brandId, colorId, serialNumber, name, priceBigDecimal,
                discountPriceBigDecimal, launchLocalDate, origin, description, salesVolume, points, imageUrls);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "插入鞋子成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "插入鞋子失败");
        }
    }

    /**
     * 删除鞋子（自动删除所有图片）
     */
    @PostMapping("/deleteShoe")
    @ApiOperation("删除鞋子")
    public ResponseResult<Boolean> deleteShoe(@RequestParam("shoeId") Integer shoeId) {
        Boolean result = shoeService.deleteShoe(shoeId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "删除鞋子成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "删除鞋子失败");
        }
    }

    /**
     * 更新鞋子（支持批量图片url）
     */
    @PostMapping("/updateShoe")
    @ApiOperation("更新鞋子")
    public ResponseResult<Boolean> updateShoe(
            @RequestParam("shoeId") Integer shoeId,
            @RequestParam(value = "typeId", required = false) Integer typeId,
            @RequestParam(value = "brandId", required = false) Integer brandId,
            @RequestParam(value = "colorId", required = false) Integer colorId,
            @RequestParam(value = "serialNumber", required = false) String serialNumber,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "price", required = false) Double price,
            @RequestParam(value = "discountPrice", required = false) Double discountPrice,
            @RequestParam(value = "launchDate", required = false) String launchDate,
            @RequestParam(value = "origin", required = false) String origin,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "salesVolume", required = false) Integer salesVolume,
            @RequestParam(value = "points", required = false) Integer points,
            @RequestParam(value = "shoeDisabled", required = false) Boolean shoeDisabled,
            @RequestParam(value = "imageUrls", required = false) List<String> imageUrls) {
        BigDecimal priceBigDecimal = price != null ? new BigDecimal(price.toString()) : null;
        BigDecimal discountPriceBigDecimal = discountPrice != null ? new BigDecimal(discountPrice.toString()) : null;
        LocalDate launchLocalDate = null;
        if (launchDate != null && !launchDate.isEmpty()) {
            launchLocalDate = LocalDate.parse(launchDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        Boolean result = shoeService.updateShoe(shoeId, typeId, brandId, colorId, serialNumber, name,
                priceBigDecimal, discountPriceBigDecimal, launchLocalDate, origin, description, salesVolume, points, shoeDisabled, imageUrls);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "更新鞋子成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "更新鞋子失败");
        }
    }

    /**
     * 分页获取鞋子
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    @PostMapping("/getPage")
    @ApiOperation("分页获取鞋子")
    public ResponseResult<PageInfo<Shoe>> getPage(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        PageInfo<Shoe> pageResult = shoeService.getPage(pageNum, pageSize);
        if (pageResult != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "分页获取鞋子成功", pageResult);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "分页获取鞋子失败");
        }
    }

    /**
     * 根据ID获取鞋子
     *
     * @param shoeId
     * @return
     */
    @PostMapping("/getById")
    @ApiOperation("根据ID获取鞋子")
    public ResponseResult<Shoe> getById(@RequestParam("shoeId") Integer shoeId) {
        Shoe shoe = shoeService.getById(shoeId);
        if (shoe != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取鞋子成功", shoe);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取鞋子失败");
        }
    }

    /**
     * 启用/禁用鞋子
     *
     * @param shoeId
     * @return
     */
    @PostMapping("/toggleStatus")
    @ApiOperation("启用/禁用鞋子")
    public ResponseResult<Boolean> toggleStatus(@RequestParam("shoeId") Integer shoeId) {
        Boolean result = shoeService.toggleStatus(shoeId);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "切换鞋子状态成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "切换鞋子状态失败");
        }
    }

    /**
     * 根据品牌ID获取鞋子
     *
     * @param brandId
     * @return
     */
    @PostMapping("/getByBrandId")
    @ApiOperation("根据品牌ID获取鞋子")
    public ResponseResult<List<Shoe>> getByBrandId(@RequestParam("brandId") Integer brandId) {
        List<Shoe> shoes = shoeService.getByBrandId(brandId);
        if (shoes != null && shoes.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "根据品牌ID获取鞋子成功", shoes);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "根据品牌ID获取鞋子失败");
        }
    }

    /**
     * 根据类型ID获取鞋子
     *
     * @param typeId
     * @return
     */
    @PostMapping("/getByTypeId")
    @ApiOperation("根据类型ID获取鞋子")
    public ResponseResult<List<Shoe>> getByTypeId(@RequestParam("typeId") Integer typeId) {
        List<Shoe> shoes = shoeService.getByTypeId(typeId);
        if (shoes != null && shoes.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "根据类型ID获取鞋子成功", shoes);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "根据类型ID获取鞋子失败");
        }
    }

    /**
     * 根据颜色ID获取鞋子
     *
     * @param colorId
     * @return
     */
    @PostMapping("/getByColorId")
    @ApiOperation("根据颜色ID获取鞋子")
    public ResponseResult<List<Shoe>> getByColorId(@RequestParam("colorId") Integer colorId) {
        List<Shoe> shoes = shoeService.getByColorId(colorId);
        if (shoes != null && shoes.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "根据颜色ID获取鞋子成功", shoes);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "根据颜色ID获取鞋子失败");
        }
    }

    /**
     * 上传鞋子图片
     *
     * @param image 图片文件
     * @return 上传结果
     */
    @ApiOperation("上传鞋子图片")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "image", value = "上传鞋子图片文件对象", required = true, paramType = "query", dataType = "MultipartFile", dataTypeClass = MultipartFile.class, defaultValue = "")})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "上传成功"),
            @ApiResponse(code = 500, message = "上传失败")
    })
    @PostMapping("/uploadImage")
    public ResponseResult<String> uploadImage(@RequestPart MultipartFile image) {
        String result = uploadService.upload(uploadPath, image);
        if (result != null) {
            // 返回图片访问路径
            return ResponseResult.success("上传成功", result);
        } else {
            return ResponseResult.failure("上传失败");
        }
    }

    /**
     * 获取鞋子图片
     *
     * @param filename 文件名
     * @return 图片字节数组
     */
    @GetMapping("/getImage/{filename:.+}")
    @ApiOperation("获取鞋子图片")
    public ResponseEntity<byte[]> getImage(@PathVariable String filename) {
        File file = new File(uploadPath, filename);
        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }
        try {
            byte[] imageBytes = Files.readAllBytes(file.toPath());
            String contentType = getContentType(filename);
            return ResponseEntity.ok()
                    .header("Content-Type", contentType)
                    .body(imageBytes);
        } catch (IOException e) {
            return ResponseEntity.status(500).build();
        }
    }

    /**
     * 根据文件名获取内容类型
     *
     * @param filename 文件名
     * @return 内容类型
     */
    private String getContentType(String filename) {
        String extension = filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
        switch (extension) {
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "svg":
                return "image/svg+xml";
            case "webp":
                return "image/webp";
            default:
                return "application/octet-stream";
        }
    }

    /**
     * 删除图片
     *
     * @param imgname 图片名称
     * @return 删除结果
     */
    private Boolean deleteImage(String imgname) {
        if (imgname == null || imgname.trim().isEmpty()) {
            return true;
        }
        File imgFile = new File(uploadPath, imgname);
        System.out.println("准备删除图片文件: " + imgFile.getAbsolutePath());
        if (imgFile.exists()) {
            boolean deleted = imgFile.delete();
            if (!deleted) {
                System.out.println("删除图片文件失败: " + imgFile.getAbsolutePath());
                return false;
            }
        }
        return true;
    }
}
