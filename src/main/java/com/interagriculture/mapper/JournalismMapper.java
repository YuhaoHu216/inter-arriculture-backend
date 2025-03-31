package com.interagriculture.mapper;

import com.interagriculture.entity.Journalism;
import com.interagriculture.entity.dto.JournalismDTO;
import com.interagriculture.entity.vo.JournalismVO;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (Journalism)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-14 15:52:14
 */
public interface JournalismMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Journalism queryById(Integer id);

    /**
     * 查询指定行数据
     *
     * @param journalism 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<Journalism> queryAllByLimit(Journalism journalism, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param journalism 查询条件
     * @return 总行数
     */
    long count(Journalism journalism);

    /**
     * 新增数据
     *
     * @param journalismDTO 实例对象
     * @return 影响行数
     */
    int insert(JournalismDTO journalismDTO);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<Journalism> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<Journalism> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<Journalism> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<Journalism> entities);

    /**
     * 修改数据
     *
     * @param journalismDTO 实例对象
     * @return 影响行数
     */
    int update(JournalismDTO journalismDTO);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

    void insertOrUpdate(Journalism journalism);

    /**
     * 获取所有的新闻信息
     * @return
     */
    @Select("select * from journalism")
    List<Journalism> getAllJournalism();
}

