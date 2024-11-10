package com.interagriculture.controller;

import com.interagriculture.common.Result;
import com.interagriculture.entity.UserInfo;
import com.interagriculture.service.UserInfoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.io.IOException;

/**
 * @author 10 2024/10/24
 */
@RestController
@RequestMapping("/adminUserInfo")
public class AdminUserInfoController {

     @Resource
     private UserInfoService userInfoService;
     /**
      * 添加或更新成员信息
      */
     @PostMapping("/saveOrUpdateInfo")
     public Result saveOrUpdateInfo(@RequestBody @Valid UserInfo userInfo,
                                    @RequestParam(required = false,name = "pictureCover") MultipartFile avatarCover,
                                    @RequestParam(required = false,name = "pictureFile") MultipartFile avatarFile) throws IOException {
               userInfoService.saveOrUpdateInfo(userInfo,avatarCover,avatarFile);
          return Result.ok();
     }

     @GetMapping("/{id}")
     public Result<UserInfo> getById(@PathVariable @NotNull Integer id){
          return Result.ok(userInfoService.selectById(id));
     }
}
