package com.interagriculture.service;

import com.interagriculture.common.PageResult;
import com.interagriculture.entity.TeacherInfo;
import com.interagriculture.entity.query.TeacherInfoQuery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.multipart.MultipartFile;

/**
 * (TeacherInfo)表服务接口
 *
 * @author makejava
 * @since 2024-11-13 22:08:27
 */
public interface TeacherInfoService {

    /**
     * 通过ID查询单条数据
     *
     * @param teacherId 主键
     * @return 实例对象
     */
    TeacherInfo queryById(Integer teacherId);

    /**
     * 新增数据
     *
     * @param teacherInfo 实例对象
     * @return 实例对象
     */
    TeacherInfo insert(TeacherInfo teacherInfo);

    /**
     * 修改数据
     *
     * @param teacherInfo 实例对象
     * @return 实例对象
     */
    TeacherInfo update(TeacherInfo teacherInfo);

    /**
     * 通过主键删除数据
     *
     * @param teacherId 主键
     * @return 是否成功
     */
    boolean deleteById(Integer teacherId);

    /**
     * 新增或修改
     * @param teacherInfo
     * @param picture
     */
    void saveOrUpdateInfo(TeacherInfo teacherInfo, MultipartFile picture);

    /**
     * 分页查询
     * @param teacherInfoQuery
     * @return
     */
    PageResult findByPage(TeacherInfoQuery teacherInfoQuery);
}
