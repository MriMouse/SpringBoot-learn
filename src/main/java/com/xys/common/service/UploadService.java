package com.xys.common.service;

import org.springframework.web.multipart.MultipartFile;

public interface UploadService {
    String upload(String path, MultipartFile file);
}
