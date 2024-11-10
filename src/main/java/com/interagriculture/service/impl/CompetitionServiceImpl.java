package com.interagriculture.service.impl;

import com.github.pagehelper.PageHelper;
import com.interagriculture.entity.Competition;
import com.interagriculture.entity.query.CompetitionQuery;
import com.interagriculture.mapper.CompetitionMapper;
import com.interagriculture.service.CompetitionService;
import com.interagriculture.utils.StringTools;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import javax.annotation.Resource;
import java.util.List;

/**
 * (Competition)表服务实现类
 *
 * @author makejava
 * @since 2024-10-24 19:14:15
 */
@Service("competitionService")
public class CompetitionServiceImpl implements CompetitionService {
    @Resource
    private CompetitionMapper competitionMapper;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Competition queryById(Integer id) {
        return this.competitionMapper.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param competition 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @Override
    public Page<Competition> queryByPage(Competition competition, PageRequest pageRequest) {
        long total = this.competitionMapper.count(competition);
        return new PageImpl<>(this.competitionMapper.queryAllByLimit(competition, pageRequest), pageRequest, total);
    }

    /**
     * 新增数据
     *
     * @param competition 实例对象
     * @return 实例对象
     */
    @Override
    public Competition insert(Competition competition) {
        this.competitionMapper.insert(competition);
        return competition;
    }

    /**
     * 修改数据
     *
     * @param competition 实例对象
     * @return 实例对象
     */
    @Override
    public Competition update(Competition competition) {
        this.competitionMapper.update(competition);
        return this.queryById(competition.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Integer id) {
        return this.competitionMapper.deleteById(id) > 0;
    }

    /**
     * 查询竞赛信息
     * @param competitionQuery
     * @return
     */
    @Override
    public List<Competition> findCompetitionInfo(CompetitionQuery competitionQuery) {
        if(competitionQuery == null){
            List<Competition> competitions = competitionMapper.selectByPage(competitionQuery);
            return competitions;
        }
        if(competitionQuery.getPageNum()!=null && competitionQuery.getPageSize()!=null){
            PageHelper.startPage(competitionQuery.getPageNum(),competitionQuery.getPageSize());
        }
        if(!StringTools.isEmpty(competitionQuery.getOrderBy())){
            PageHelper.orderBy(competitionQuery.getOrderBy());
        }
        List<Competition> competitions = competitionMapper.selectByPage(competitionQuery);
        return competitions;
    }
}
