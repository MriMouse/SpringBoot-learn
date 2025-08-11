package com.xys.common.service.impl;

import com.xys.common.service.UploadService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class UploadServiceImpl implements UploadService {

    @Override
    public String upload(String path, MultipartFile image) {
        String result = null;
        try {
            System.out.println("开始上传文件...");


            if (image == null || image.isEmpty()) {
                System.out.println("文件为空或不存在");
                return result;
            }


            String originalFilename = image.getOriginalFilename();
            System.out.println("原始文件名: " + originalFilename);
            if (originalFilename == null || originalFilename.trim().isEmpty()) {
                System.out.println("文件名为空");
                return result;
            }


            File uploadDir = new File(path);
            System.out.println("上传目录路径: " + uploadDir.getAbsolutePath());
            System.out.println("上传目录是否存在: " + uploadDir.exists());

            if (!uploadDir.exists()) {
                System.out.println("尝试创建目录...");
                boolean created = uploadDir.mkdirs();
                System.out.println("创建目录结果: " + created);
                if (!created) {
                    System.out.println("无法创建上传目录");
                    return result;
                }
            }

            //生成唯一文件名 by UUID，保留原始扩展名
            String ext = "";
            int dotIndex = originalFilename.lastIndexOf('.');
            if (dotIndex >= 0) {
                ext = originalFilename.substring(dotIndex);
            }
            String uniqueFilename = UUID.randomUUID().toString() + ext;
            System.out.println("唯一文件名: " + uniqueFilename);

            String filePath = path + uniqueFilename;
            File dest = new File(filePath);
            System.out.println("目标文件路径: " + dest.getAbsolutePath());


            System.out.println("开始复制文件...");
            Files.copy(image.getInputStream(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("文件复制成功");

            return uniqueFilename;

        } catch (IOException e) {
            System.err.println("文件上传失败 - IOException: " + e.getMessage());
            e.printStackTrace();
            return result;
        } catch (Exception e) {
            System.err.println("文件上传失败 - Exception: " + e.getMessage());
            e.printStackTrace();
            return result;
        }
    }
}
