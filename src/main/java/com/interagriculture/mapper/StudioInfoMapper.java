package com.interagriculture.mapper;

import com.interagriculture.entity.StudioInfo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (StudioInfo)表数据库访问层
 *
 * @author makejava
 * @since 2024-10-24 19:13:16
 */
public interface StudioInfoMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    StudioInfo queryById(Integer id);

    /**
     * 查询指定行数据
     *
     * @param studioInfo 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<StudioInfo> queryAllByLimit(StudioInfo studioInfo, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param studioInfo 查询条件
     * @return 总行数
     */
    long count(StudioInfo studioInfo);

    /**
     * 新增数据
     *
     * @param studioInfo 实例对象
     * @return 影响行数
     */
    int insert(StudioInfo studioInfo);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<StudioInfo> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<StudioInfo> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<StudioInfo> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<StudioInfo> entities);

    /**
     * 修改数据
     *
     * @param studioInfo 实例对象
     * @return 影响行数
     */
    int update(StudioInfo studioInfo);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    void deleteById(Integer id);

    /**
     * 查询基本信息
     * @return
     */
    @Select("select * from studio_info")
    List<StudioInfo> selectEssInfo();

    void insertOrUpdate(StudioInfo studioInfo);
}

