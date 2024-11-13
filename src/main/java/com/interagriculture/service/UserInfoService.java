package com.interagriculture.service;

import com.interagriculture.common.PageResult;
import com.interagriculture.entity.UserInfo;
import com.interagriculture.entity.query.UserInfoQuery;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * (UserInfo)表服务接口
 *
 * @author makejava
 * @since 2024-10-23 17:20:20
 */
public interface UserInfoService {



    PageResult selectByPage(UserInfoQuery userInfoQuery);

    void saveOrUpdateInfo(UserInfo userInfo,MultipartFile picture) throws IOException;

    UserInfo selectById(Integer id);

    void deleteById(Integer teacherId);
}
