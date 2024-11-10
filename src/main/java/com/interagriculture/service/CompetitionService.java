package com.interagriculture.service;

import com.interagriculture.entity.Competition;
import com.interagriculture.entity.query.CompetitionQuery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

/**
 * (Competition)表服务接口
 *
 * @author makejava
 * @since 2024-10-24 19:14:15
 */
public interface CompetitionService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Competition queryById(Integer id);

    /**
     * 分页查询
     *
     * @param competition 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<Competition> queryByPage(Competition competition, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param competition 实例对象
     * @return 实例对象
     */
    Competition insert(Competition competition);

    /**
     * 修改数据
     *
     * @param competition 实例对象
     * @return 实例对象
     */
    Competition update(Competition competition);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);

    /**
     * 查询竞赛信息
     * @param competitionQuery
     * @return
     */
    List<Competition> findCompetitionInfo(CompetitionQuery competitionQuery);

}
