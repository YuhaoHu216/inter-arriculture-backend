package com.interagriculture.service;

import com.interagriculture.common.PageResult;
import com.interagriculture.entity.Achievement;
import com.interagriculture.entity.query.AchievementQuery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

/**
 * (Achievement)表服务接口
 *
 * @author makejava
 * @since 2024-10-24 19:14:25
 */
public interface AchievementService {

    /**
     * 通过ID查询单条数据
     *
     * @param userId 主键
     * @return 实例对象
     */
    Achievement queryById(Integer userId);

    /**
     * 新增数据
     *
     * @param achievement 实例对象
     * @return 实例对象
     */
    Achievement insert(Achievement achievement);

    /**
     * 修改数据
     *
     * @param achievement 实例对象
     * @return 实例对象
     */
    Achievement update(Achievement achievement);

    /**
     * 通过主键删除数据
     *
     * @param userId 主键
     * @return 是否成功
     */
    boolean deleteById(Integer userId);

    PageResult selectByPage(AchievementQuery achievementQuery);

    void saveOrUpdateInfo(Achievement achievement);

}
