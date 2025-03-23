package com.interagriculture.mapper;

import com.interagriculture.entity.Achievement;
import com.interagriculture.entity.query.AchievementQuery;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (Achievement)表数据库访问层
 *
 * @author makejava
 * @since 2024-10-24 19:14:25
 */
public interface AchievementMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param userId 主键
     * @return 实例对象
     */
    Achievement queryById(Integer userId);

    /**
     * 查询指定行数据
     *
     * @param achievement 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<Achievement> queryAllByLimit(Achievement achievement, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param achievementQuery 查询条件
     * @return 总行数
     */
    long count(AchievementQuery achievementQuery);

    /**
     * 新增数据
     *
     * @param achievement 实例对象
     * @return 影响行数
     */
    @Insert("insert into achievement(members, achievement_name, impact_factor, type, digest, date)" +
            "values " +
            "(#{members},#{achievementName},#{impactFactor},#{type},#{digest},#{date})")
    int insert(Achievement achievement);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<Achievement> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<Achievement> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<Achievement> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<Achievement> entities);

    /**
     * 修改数据
     *
     * @param achievement 实例对象
     * @return 影响行数
     */
    int update(Achievement achievement);

    /**
     * 通过主键删除数据
     *
     * @param userId 主键
     * @return 影响行数
     */
    int deleteById(Integer userId);

    List<Achievement> selectByPage(AchievementQuery achievementQuery);


    void insertOrUpdate(Achievement achievement);
}

