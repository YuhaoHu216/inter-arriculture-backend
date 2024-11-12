package com.interagriculture.mapper;

import com.interagriculture.entity.Data;
import com.interagriculture.entity.query.DataQuery;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (Data)表数据库访问层
 *
 * @author makejava
 * @since 2024-10-24 19:14:05
 */
public interface DataMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param dataId 主键
     * @return 实例对象
     */
    Data queryById(Integer dataId);

    /**
     * 查询指定行数据
     *
     * @param data 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<Data> queryAllByLimit(Data data, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param dataQuery 查询条件
     * @return 总行数
     */
    long count(DataQuery dataQuery);

    /**
     * 新增数据
     *
     * @param data 实例对象
     * @return 影响行数
     */
    int insert(Data data);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<Data> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<Data> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<Data> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<Data> entities);

    /**
     * 修改数据
     *
     * @param data 实例对象
     * @return 影响行数
     */
    int update(Data data);

    /**
     * 通过主键删除数据
     *
     * @param dataId 主键
     * @return 影响行数
     */
    int deleteById(Integer dataId);

    /**
     * 分页查询
     * @param dataQuery
     * @return
     */
    List<Data> selectByPage(DataQuery dataQuery);

    void insertOrUpdate(Data data);
}

