package com.interagriculture.service;

import com.interagriculture.entity.StudioInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * (StudioInfo)表服务接口
 *
 * @author makejava
 * @since 2024-10-24 19:13:18
 */
public interface StudioInfoService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    StudioInfo queryById(Integer id);

    /**
     * 分页查询
     *
     * @param studioInfo 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<StudioInfo> queryByPage(StudioInfo studioInfo, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param studioInfo 实例对象
     * @return 实例对象
     */
    StudioInfo insert(StudioInfo studioInfo);

    /**
     * 修改数据
     *
     * @param studioInfo 实例对象
     * @return 实例对象
     */
    StudioInfo update(StudioInfo studioInfo);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);

    /**
     * 查询实验室基本信息
     * @return
     */
    List<StudioInfo> findEssInfo();

    /**
     * 更新实验室信息
     * @param studioInfo
     * @param picture
     */
    void saveOrUpdateInfo(StudioInfo studioInfo, MultipartFile picture);
}
