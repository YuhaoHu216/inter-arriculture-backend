package com.interagriculture.mapper;

import com.interagriculture.entity.JournalismMain;
import com.interagriculture.entity.dto.JournalismDTO;
import com.interagriculture.entity.vo.JournalismDetailVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (JournalismMain)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-14 16:21:58
 */
public interface JournalismMainMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    JournalismMain queryById(Integer id);

    /**
     * 查询指定行数据
     *
     * @param journalismMain 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<JournalismMain> queryAllByLimit(JournalismMain journalismMain, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param journalismMain 查询条件
     * @return 总行数
     */
    long count(JournalismMain journalismMain);

    /**
     * 新增数据
     *
     * @param journalismMain 实例对象
     */
    void insert(JournalismMain journalismMain,Integer journalismId);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<JournalismMain> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<JournalismMain> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<JournalismMain> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<JournalismMain> entities);

    /**
     * 修改数据
     *
     * @param journalismMain 实例对象
     * @return 影响行数
     */
    void update(JournalismMain journalismMain);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

    void insertOrUpdate(JournalismMain journalismMain);

    @Select("select * from journalism_main where journalism_id= #{journalismId}")
    List<JournalismMain> selectByJournalismId(Integer journalismId);

    @Delete("delete from journalism_main where journalism_id=#{journalismId}")
    void deleteByJournalismId(Integer journalismId);

    @Select("select * from journalism_main where journalism_id=#{journalismId}")
    List<JournalismMain> selectPictureByJournalismId(Integer journalismId);

    @Select("select * from journalism_main where journalism_id = #{id}")
    JournalismDetailVO getByjournalismId(Integer id);

    /**
     * 插入一条mainBody
     * @param journalismDTO
     * @param journalismId
     */
//    @Insert("insert into journalism_main(journalism_id, main_body) values (#{journalismId},#{mainBody})")
//    void insert(JournalismDTO journalismDTO, Integer journalismId);
}

