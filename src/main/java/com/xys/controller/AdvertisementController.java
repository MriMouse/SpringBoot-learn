package com.xys.controller;


import com.github.pagehelper.PageInfo;
import com.xys.common.service.UploadService;
import com.xys.pojo.Advertisement;
import com.xys.service.AdvertisementService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

@Api(tags = "广告相关接口")
@RequestMapping("/ad")
@RestController
public class AdvertisementController {
    @Autowired
    private AdvertisementService advertisementService;
    @Autowired
    private UploadService uploadService;
    @Value("${file.upload.path}")
    private String uploadPath;

    /**
     * 获取所有广告
     *
     * @return
     */
    @PostMapping("/getAll")
    @ApiOperation("获取所有广告")
    public ResponseResult<List<Advertisement>> getAll() {
        List<Advertisement> advertisements = advertisementService.getAll();
        if (advertisements.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取所有广告成功", advertisements);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取所有广告失败");
        }
    }

    /**
     * 插入广告
     *
     * @param companyName
     * @param fee
     * @param periodDate
     * @param img
     * @param url
     * @return
     */
    @PostMapping("/insertAdvertisement")
    @ApiOperation("插入广告")
    public ResponseResult<Boolean> insertAdvertisement(
            @RequestParam("companyName") String companyName,
            @RequestParam("fee") String fee,
            @RequestParam("periodDate") String periodDate,
            @RequestParam("img") String img,
            @RequestParam("url") String url) {
        //System.out.println("参数列表顺序：companyName, fee, periodDate, img, url");
        //System.out.println("接收到的参数 - companyName: " + companyName + ", fee: " + fee + ", periodDate: " + periodDate + ", img: " + img + ", url: " + url);
        java.math.BigDecimal feeDecimal;
        java.util.Date periodDateObj;
        try {
            feeDecimal = new java.math.BigDecimal(fee);
        } catch (Exception e) {
            return ResponseResult.failure(ResponseResult.FAILED, "fee格式错误");
        }
        try {
            periodDateObj = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(periodDate);
        } catch (Exception e) {
            return ResponseResult.failure(ResponseResult.FAILED, "periodDate格式错误，需为yyyy-MM-dd");
        }
        Boolean result = advertisementService.insertAdvertisement(companyName, feeDecimal, periodDateObj, url, img);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "插入广告成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "插入广告失败");
        }
    }

    @GetMapping("/getImage/{filename:.+}")
    @ApiOperation("获取广告图片")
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
     * 删除广告
     *
     * @param companyName
     * @param imgname
     * @return
     */
    @PostMapping("/deleteAdvertisement")
    @ApiOperation("删除广告")
    public ResponseResult<Boolean> deleteAdvertisement(String companyName, String imgname) {
        Boolean result = advertisementService.deleteAdvertisement(companyName);
        if (result) {
            // 删除图片
            Boolean imgResult = deleteImage(imgname);
            if (!imgResult) {
                return ResponseResult.failure(ResponseResult.FAILED, "删除广告成功，但删除图片失败");
            }
            return ResponseResult.success(ResponseResult.SUCCESS, "删除广告成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "删除广告失败");
        }
    }

    /**
     * 删除图片
     *
     * @param imgname
     * @return
     */
    private Boolean deleteImage(String imgname) {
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

    /**
     * 更新广告
     *
     * @param id
     * @param companyName
     * @param fee
     * @param periodDate
     * @param img
     * @param url
     * @return
     */
    @PostMapping("/updateAdvertisement")
    @ApiOperation("更新广告")
    public ResponseResult<Boolean> updateAdvertisement(
            @RequestParam(value = "id", required = false) Integer id,
            @RequestParam(value = "companyName", required = false) String companyName,
            @RequestParam(value = "fee", required = false) String fee,
            @RequestParam(value = "periodDate", required = false) String periodDate,
            @RequestParam(value = "img", required = false) String img,
            @RequestParam(value = "url", required = false) String url,
            @RequestParam(value = "oldImg", required = false) String oldImg
    ) {
        java.math.BigDecimal feeDecimal;
        java.util.Date periodDateObj;
        try {
            feeDecimal = new java.math.BigDecimal(fee);
        } catch (Exception e) {
            return ResponseResult.failure(ResponseResult.FAILED, "fee格式错误");
        }
        try {
            periodDateObj = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(periodDate);
        } catch (Exception e) {
            return ResponseResult.failure(ResponseResult.FAILED, "periodDate格式错误，需为yyyy-MM-dd");
        }
        Boolean result = advertisementService.updateAdvertisement(id, companyName, feeDecimal, periodDateObj, img, url);
        if (result) {
            if (oldImg != "WSY") {
                // 如果oldImg不是默认值WSY，则删除旧图片
                Boolean imgResult = deleteImage(oldImg);
                if (!imgResult) {
                    return ResponseResult.failure(ResponseResult.FAILED, "更新广告成功，但删除旧图片失败");
                }
            }
            return ResponseResult.success(ResponseResult.SUCCESS, "更新广告成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "更新广告失败");
        }
    }

    /**
     * 分页获取广告
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    @PostMapping("/getPage")
    @ApiOperation("分页获取广告")
    public ResponseResult<PageInfo<Advertisement>> getPage(Integer pageNum, Integer pageSize) {
        PageInfo<Advertisement> pageResult = advertisementService.getPage(pageNum, pageSize);
        if (pageResult != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "分页获取广告成功", pageResult);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "分页获取广告失败");
        }
    }

    /**
     * 上传图片
     *
     * @param image 图片文件
     * @return 上传结果
     */
    @ApiOperation("上传广告图片")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "image", value = "上传广告图片文件对象", required = true, paramType = "query", dataType = "MultipartFile", dataTypeClass = MultipartFile.class, defaultValue = "")})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "上传成功"),
            @ApiResponse(code = 500, message = "上传失败")
    })
    @PostMapping("/uploadImage")
    public ResponseResult<String> uploadImage(@RequestPart MultipartFile image) {
        // 使用原始文件名
        String originalFilename = image.getOriginalFilename();

        String result = uploadService.upload(uploadPath, image);
        if (result != null) {
            // 返回图片访问路径
            String imageUrl = result;
            return ResponseResult.success("上传成功", imageUrl);
        } else {
            return ResponseResult.failure("上传失败");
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
}
