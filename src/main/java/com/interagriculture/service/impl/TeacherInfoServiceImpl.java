package com.interagriculture.service.impl;

import com.interagriculture.common.Constants;
import com.interagriculture.common.CustomException;
import com.interagriculture.entity.TeacherInfo;
import com.interagriculture.enums.ExceptionCodeEnum;
import com.interagriculture.mapper.TeacherInfoMapper;
import com.interagriculture.service.TeacherInfoService;
import com.interagriculture.utils.UploadFileUtil;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * (TeacherInfo)表服务实现类
 *
 * @author makejava
 * @since 2024-11-13 22:08:27
 */
@Service("teacherInfoService")
public class TeacherInfoServiceImpl implements TeacherInfoService {
    @Resource
    private TeacherInfoMapper teacherInfoMapper;
    @Resource
    private UploadFileUtil uploadFileUtil;

    /**
     * 通过ID查询单条数据
     *
     * @param teacherId 主键
     * @return 实例对象
     */
    @Override
    public TeacherInfo queryById(Integer teacherId) {
        return this.teacherInfoMapper.queryById(teacherId);
    }

    /**
     * 分页查询
     *
     * @param teacherInfo 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @Override
    public Page<TeacherInfo> queryByPage(TeacherInfo teacherInfo, PageRequest pageRequest) {
        long total = this.teacherInfoMapper.count(teacherInfo);
        return new PageImpl<>(this.teacherInfoMapper.queryAllByLimit(teacherInfo, pageRequest), pageRequest, total);
    }

    /**
     * 新增数据
     *
     * @param teacherInfo 实例对象
     * @return 实例对象
     */
    @Override
    public TeacherInfo insert(TeacherInfo teacherInfo) {
        this.teacherInfoMapper.insert(teacherInfo);
        return teacherInfo;
    }

    /**
     * 修改数据
     *
     * @param teacherInfo 实例对象
     * @return 实例对象
     */
    @Override
    public TeacherInfo update(TeacherInfo teacherInfo) {
        this.teacherInfoMapper.update(teacherInfo);
        return this.queryById(teacherInfo.getTeacherId());
    }

    /**
     * 通过主键删除数据
     *
     * @param teacherId 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Integer teacherId) {
        int delete = teacherInfoMapper.deleteById(teacherId);
        TeacherInfo teacherInfo = teacherInfoMapper.queryById(teacherId);
        if(teacherInfo==null){
            throw new CustomException(ExceptionCodeEnum.DELETE_ERROR);
        }
        uploadFileUtil.removePicture(Constants.TEACHER,teacherId,teacherInfo.getPicture());
        if(delete==0){
            throw new CustomException(ExceptionCodeEnum.DELETE_ERROR);
        }
        return false;
    }

    /**
     * 保存或更新
     * @param teacherInfo
     * @param picture
     */
    @Override
    public void saveOrUpdateInfo(TeacherInfo teacherInfo, MultipartFile picture) {
        if(teacherInfo.getTeacherId()==null){
            teacherInfoMapper.insert(teacherInfo);
        }
        String searchPath = uploadFileUtil.uploadUserFile(Constants.TEACHER, teacherInfo.getTeacherId(), picture);
        teacherInfo.setPicture(searchPath);
        teacherInfoMapper.insertOrUpdate(teacherInfo);
    }
}
