package com.interagriculture.mapper;

import com.interagriculture.entity.TeacherInfo;
import com.interagriculture.entity.query.TeacherInfoQuery;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (TeacherInfo)表数据库访问层
 *
 * @author makejava
 * @since 2024-11-13 22:08:27
 */
public interface TeacherInfoMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param teacherId 主键
     * @return 实例对象
     */
    TeacherInfo queryById(Integer teacherId);

    /**
     * 查询指定行数据
     *
     * @param teacherInfo 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<TeacherInfo> queryAllByLimit(TeacherInfo teacherInfo, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param teacherInfoQuery 查询条件
     * @return 总行数
     */
    long count(TeacherInfoQuery teacherInfoQuery);

    /**
     * 新增数据
     *
     * @param teacherInfo 实例对象
     * @return 影响行数
     */
    @Insert("insert into teacher_info(teacher_name, title, email, picture, research, office) " +
            "values " +
            "(#{teacherName},#{title},#{email},#{picture},#{research},#{office})")
    int insert(TeacherInfo teacherInfo);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<TeacherInfo> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<TeacherInfo> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<TeacherInfo> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<TeacherInfo> entities);

    /**
     * 修改数据
     *
     * @param teacherInfo 实例对象
     * @return 影响行数
     */
    @Update("update teacher_info set teacher_name = #{teacherName},title = #{title},email = #{email},picture = #{picture}," +
            "research = #{research},office = #{office} where teacher_id = #{teacherId}")
    int update(TeacherInfo teacherInfo);

    /**
     * 通过主键删除数据
     *
     * @param teacherId 主键
     * @return 影响行数
     */
    int deleteById(Integer teacherId);

    void insertOrUpdate(TeacherInfo teacherInfo);

    List<TeacherInfo> queryAllByPage(TeacherInfoQuery teacherInfoQuery);
}

