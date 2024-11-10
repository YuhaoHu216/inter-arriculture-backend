package com.interagriculture.utils;

import com.interagriculture.common.FilePathConstants;
import com.interagriculture.entity.UserInfo;
import com.interagriculture.mapper.UserInfoMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;

/**
 * 上传图片存入图片工具
 * @author 10 2024/10/24
 */
@Component
public class UploadFileUtil {
     @Value("${file.upload.path}")
     private String filePath;
     @Resource
     private UserInfoMapper userInfoMapper;


     /**
      * 存入用户信息图片
      * @param avatarCover 大图 avatarFile小图
      * @return
      */
     public void uploadUserFile(UserInfo userInfo, MultipartFile avatarCover, MultipartFile avatarFile) throws IOException {
          String path = filePath+ FilePathConstants.用户图片地址;
          File file = new File(path);
          if(!file.exists()){
               file.mkdir();
          }
          String filePath = file.getPath()+ "/" + userInfo.getStudentId() + FilePathConstants.图片后缀;
          avatarFile.transferTo(new File(filePath));
          avatarCover.transferTo(new File(filePath+FilePathConstants.cover图));
          String dataFile = filePath + " " + filePath+FilePathConstants.cover图;
          UserInfo updateInfo = new UserInfo();
          updateInfo.setId(userInfo.getId());
          updateInfo.setPicture(dataFile);
          userInfoMapper.updateByUserId(updateInfo);
     }
}
