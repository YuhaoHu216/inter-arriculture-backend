package com.interagriculture.mapper;

import com.interagriculture.entity.Competition;
import com.interagriculture.entity.query.CompetitionQuery;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (Competition)表数据库访问层
 *
 * @author makejava
 * @since 2024-10-24 19:14:15
 */
public interface CompetitionMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Competition queryById(Integer id);

    /**
     * 查询指定行数据
     *
     * @param competition 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<Competition> queryAllByLimit(Competition competition, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param competitionQuery 查询条件
     * @return 总行数
     */
    long count(CompetitionQuery competitionQuery);

    /**
     * 新增数据
     *
     * @param competition 实例对象
     * @return 影响行数
     */
    int insert(Competition competition);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<Competition> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<Competition> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<Competition> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<Competition> entities);

    /**
     * 修改数据
     *
     * @param competition 实例对象
     * @return 影响行数
     */
    int update(Competition competition);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

    List<Competition> selectByPage(CompetitionQuery competitionQuery);

    /**
     * 插入或更新
     * @param competition
     */
    void insertOrUpdate(Competition competition);
}

