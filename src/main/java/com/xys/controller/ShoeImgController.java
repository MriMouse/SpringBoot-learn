package com.xys.controller;

import com.xys.common.service.UploadService;
import com.xys.pojo.ShoeImg;
import com.xys.service.ShoeImgService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

@Api(tags = "鞋子图片相关接口")
@RestController
@RequestMapping("/shoeImg")
public class ShoeImgController {
    @Autowired
    private ShoeImgService shoeImgService;
    @Autowired
    private UploadService uploadService;
    @Value("${file.upload.path}")
    private String uploadPath;

    @ApiOperation("上传鞋子图片")
    @PostMapping("/upload")
    public ResponseResult<String> uploadImage(@RequestPart MultipartFile image) {
        String result = uploadService.upload(uploadPath, image);
        if (result != null) {
            return ResponseResult.success("上传成功", result);
        } else {
            return ResponseResult.failure("上传失败");
        }
    }

    @ApiOperation("添加鞋子图片记录")
    @PostMapping("/add")
    public ResponseResult<Boolean> addShoeImg(@RequestParam Integer shoeId, @RequestParam String imagePath) {
        ShoeImg shoeImg = new ShoeImg(shoeId, imagePath);
        boolean result = shoeImgService.insertImage(shoeImg);
        if (result) {
            return ResponseResult.success("图片记录添加成功", true);
        } else {
            return ResponseResult.failure("图片记录添加失败");
        }
    }

    @ApiOperation("获取鞋子的所有图片")
    @GetMapping("/list/{shoeId}")
    public ResponseResult<List<ShoeImg>> getImagesByShoeId(@PathVariable Integer shoeId) {
        List<ShoeImg> images = shoeImgService.getImagesByShoeId(shoeId);
        return ResponseResult.success("获取成功", images);
    }

    @ApiOperation("删除鞋子图片")
    @PostMapping("/delete/{imgId}")
    public ResponseResult<Boolean> deleteImage(@PathVariable Integer imgId) {
        // 先获取图片信息，包含文件名
        ShoeImg shoeImg = shoeImgService.getImageById(imgId);
        if (shoeImg == null) {
            return ResponseResult.failure("图片记录不存在");
        }

        // 删除数据库记录
        boolean result = shoeImgService.deleteImageById(imgId);
        if (result) {
            // 删除物理文件
            Boolean fileDeleted = deleteImageFile(shoeImg.getImagePath());
            if (!fileDeleted) {
                return ResponseResult.failure("图片记录删除成功，但物理文件删除失败");
            }
            return ResponseResult.success("删除成功", true);
        } else {
            return ResponseResult.failure("删除失败");
        }
    }

    @ApiOperation("获取图片内容")
    @GetMapping("/getImage/{filename:.+}")
    public ResponseEntity<byte[]> getImage(@PathVariable String filename) {
        File file = new File(uploadPath, filename);
        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }
        try {
            byte[] imageBytes = Files.readAllBytes(file.toPath());
            String contentType = getContentType(filename);
            return ResponseEntity.ok().header("Content-Type", contentType).body(imageBytes);
        } catch (IOException e) {
            return ResponseEntity.status(500).build();
        }
    }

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
     * 删除图片物理文件
     *
     * @param imgname 图片文件名
     * @return 删除结果
     */
    private Boolean deleteImageFile(String imgname) {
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
