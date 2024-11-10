package com.interagriculture.service.impl;

import com.github.pagehelper.PageHelper;
import com.interagriculture.common.PageResult;
import com.interagriculture.entity.UserInfo;
import com.interagriculture.mapper.UserInfoMapper;
import com.interagriculture.entity.query.UserInfoQuery;
import com.interagriculture.service.UserInfoService;
import com.interagriculture.utils.UploadFileUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.List;

/**
 * (UserInfo)表服务实现类
 *
 * @author makejava
 * @since 2024-10-23 17:20:21
 */
@Service("userInfoService")
public class UserInfoServiceImpl implements UserInfoService {
    @Value("file.upload.path")
    private String filePath;
    @Resource
    private UserInfoMapper userInfoMapper;
    @Resource
    private UploadFileUtil uploadFileUtil;

    @Override
    public PageResult selectByPage(UserInfoQuery userInfoQuery) {
        UserInfo userInfo = new UserInfo();
        if(userInfoQuery!=null&&userInfoQuery.getPageNum()!=null && userInfoQuery.getPageSize()!=null){
            PageHelper.startPage(userInfoQuery.getPageNum(),userInfoQuery.getPageSize());
        }
        //默认排序  id desc
        if(userInfoQuery!=null && userInfoQuery.getOrderBy()!=null){

            PageHelper.orderBy(userInfoQuery.getOrderBy());
        }else {
            PageHelper.orderBy("id desc");
        }
        if(userInfoQuery!=null){
            BeanUtils.copyProperties(userInfoQuery,userInfo);
        }
        List<UserInfo> userInfoList = userInfoMapper.selectByPage(userInfoQuery);

        long count = userInfoMapper.count(userInfo);
        for(UserInfo userInf:userInfoList){
            userInf.setStudentId(null);
        }
        return new PageResult(count,userInfoList);
    }

    @Override
    @Transactional
    public void saveOrUpdateInfo(UserInfo userInfo, MultipartFile avatarCover,MultipartFile avatarFile) throws IOException {
        //id为空，则为添加信息
        //添加后返回id
        userInfoMapper.insertOrUpdate(userInfo);
        uploadFileUtil.uploadUserFile(userInfo,avatarCover,avatarFile);

    }

    @Override
    public UserInfo selectById(Integer id) {
        UserInfo userInfo = userInfoMapper.queryById(id);
        if(userInfo!=null){

            return userInfo;
        }
        //TODO 错误响应
        return null;
//        throw new Exception("错误请求");
    }
}
