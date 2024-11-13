package com.interagriculture.service;

import com.interagriculture.entity.TeacherInfo;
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
     * 分页查询
     *
     * @param teacherInfo 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<TeacherInfo> queryByPage(TeacherInfo teacherInfo, PageRequest pageRequest);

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
}
