package com.interagriculture.controller;

import com.interagriculture.common.Constants;
import com.interagriculture.common.CustomException;
import com.interagriculture.common.FilePathConstants;
import com.interagriculture.common.Result;
import com.interagriculture.enums.ExceptionCodeEnum;
import com.interagriculture.utils.CacheContainerUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

/**
 * @author 11 2024/11/11
 */
@RestController
@RequestMapping("/picture")
public class PicturePlaceController {
    /**
     * 处理上传图片到缓存中
     * @param type
     * @param userId
     * @param picture
     * @return
     */
    @PostMapping("/uploading")
    public Result uploading(MultipartFile picture,Integer type,Integer userId) throws IOException {
//        @RequestBody Integer type,
//        @RequestBody Integer userId,
        long size = picture.getSize();
        if(size> Constants.fiveM){
            throw new CustomException(ExceptionCodeEnum.PICTURE_TOO_LARGE);
        }
        StringBuffer stringBuffer = new StringBuffer();
        switch (type){
            case 1://实验室/地图
                stringBuffer.append(FilePathConstants.实验室图片地址);
                break;
            case 2://学生
                stringBuffer.append(FilePathConstants.学生图片地址).append(userId);
                break;
            case 3://老师
                stringBuffer.append(FilePathConstants.老师头像).append(userId);
                break;
            case 4://竞赛
                stringBuffer.append(FilePathConstants.比赛图片地址).append(userId);
                break;
        }
        CacheContainerUtil.putFile(stringBuffer.toString(),picture);
        return Result.ok();
    }
    @GetMapping("/test11")
    public String test11(MultipartFile multipartFile) throws IOException {
        File file = new File("C:\\Users\\A\\Desktop\\YM2.1\\inter_agriculture\\upload\\student");
        if(!file.exists()){
            file.mkdir();
        }
        File file1 = new File(file, multipartFile.getOriginalFilename());
        multipartFile.transferTo(file1);
        return "ok";

    }
}
