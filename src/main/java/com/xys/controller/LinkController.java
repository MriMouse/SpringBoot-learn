package com.xys.controller;

import com.github.pagehelper.PageInfo;
import com.xys.common.service.UploadService;
import com.xys.pojo.link;
import com.xys.service.LinkService;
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

@Api(tags = "链接相关接口")
@RequestMapping("/link")
@RestController
public class LinkController {

    @Autowired
    private LinkService linkService;
    @Autowired
    private UploadService uploadService;
    @Value("${file.upload.path}")
    private String uploadPath;

    /**
     * 获取所有链接
     *
     * @return
     */
    @PostMapping("/getAll")
    @ApiOperation("获取所有链接")
    public ResponseResult<List<link>> getAll() {
        List<link> links = linkService.getAll();
        if (links.size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取所有链接成功", links);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取所有链接失败");
        }
    }


    /**
     * 插入链接
     *
     * @param name
     * @param url
     * @param img
     * @param remark
     * @return
     */
    @PostMapping("/insertLink")
    @ApiOperation("插入链接")
    public ResponseResult<Boolean> insertLink(String name, String url, String img, String remark) {
        Boolean result = linkService.insertLink(name, url, img, remark);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "插入链接成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "插入链接失败");
        }
    }

    @GetMapping("/getImage/{filename:.+}")
    @ApiOperation("获取链接图片")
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
     * 删除链接
     *
     * @param name
     * @return
     */
    @PostMapping("/deleteLink")
    @ApiOperation("删除链接")
    public ResponseResult<Boolean> deleteLink(String name, String imgname) {
        Boolean result = linkService.deleteLink(name);
        if (result) {
            // 删除图片
            Boolean imgResult = deleteImage(imgname);
            if (!imgResult) {
                return ResponseResult.failure(ResponseResult.FAILED, "删除链接成功，但删除图片失败");
            }
            return ResponseResult.success(ResponseResult.SUCCESS, "删除链接成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "删除链接失败");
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
     * 更新链接
     *
     * @param id
     * @param name
     * @param url
     * @param img
     * @param remark
     * @return
     */
    @PostMapping("/updateLink")
    @ApiOperation("更新链接")
    public ResponseResult<Boolean> updateLink(Integer id, String name, String url, String img, String remark, String oldImg) {
        Boolean result = linkService.updateLink(id, name, url, img, remark);
        if (result) {
            System.out.println("旧图名字符: " + oldImg);
            if (oldImg != "WSY") {
                // 如果oldImg不是默认值WSY，则删除旧图片
                Boolean imgResult = deleteImage(oldImg);
                if (!imgResult) {
                    return ResponseResult.failure(ResponseResult.FAILED, "更新链接成功，但删除旧图片失败");
                }
            }
            return ResponseResult.success(ResponseResult.SUCCESS, "更新链接成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "更新链接失败");
        }
    }

    /**
     * 分页获取链接
     *
     * @param pageNum
     * @param pageSize
     * @return
     */
    @PostMapping("/getPage")
    @ApiOperation("分页获取链接")
    public ResponseResult<PageInfo<link>> getPage(Integer pageNum, Integer pageSize) {
        PageInfo<link> pageResult = linkService.getPage(pageNum, pageSize);
        if (pageResult != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "分页获取链接成功", pageResult);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "分页获取链接失败");
        }
    }

    /**
     * 上传图片
     *
     * @param image 图片文件
     * @return 上传结果
     */
    @ApiOperation("上传链接图片")
    @ApiImplicitParams(value = {
            @ApiImplicitParam(name = "image", value = "上传链接图片文件对象", required = true, paramType = "query", dataType = "MultipartFile", dataTypeClass = MultipartFile.class, defaultValue = "")})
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
