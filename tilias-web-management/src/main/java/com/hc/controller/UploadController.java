package com.hc.controller;

import com.hc.pojo.Result;
import com.hc.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
public class UploadController {
    //  本地存储
//    @PostMapping("/upload")
//    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
//        log.info("接收参数:{},{},{}",name,age,file);
//
//        //  获取原始文件的名称
//        String originalFilename = file.getOriginalFilename();
//
//        //  设置新的文件名称保证不重复
//        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
//        String newFileName = UUID.randomUUID().toString() + extension;
//
//        //  保存文件
//        file.transferTo(new File("F:/picture/" + newFileName));
//        return Result.success();
//    }

    //  阿里云存储
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception{
        log.info("文件上传:{}",file.getOriginalFilename());
        //  将文件交给OSS存储管理
        String url = aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename());
        log.info("文件上传OSS成功,url:{}",url);
        return Result.success(url);
    }

}
