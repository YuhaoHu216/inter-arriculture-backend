package com.interagriculture.mapper;

import com.interagriculture.entity.Project;
import com.interagriculture.entity.query.ProjectQuery;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (Project)表数据库访问层
 *
 * @author makejava
 * @since 2024-10-24 19:13:41
 */
public interface ProjectMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param projectId 主键
     * @return 实例对象
     */
    Project queryById(Integer projectId);

    /**
     * 查询指定行数据
     *
     * @param project 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<Project> queryAllByLimit(Project project, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param projectQuery 查询条件
     * @return 总行数
     */
    Long count(ProjectQuery projectQuery);

    /**
     * 新增数据
     *
     * @param project 实例对象
     * @return 影响行数
     */
    @Insert("insert into project(project_name, main_people," +
            " member, start_time, status, end_time, bri_info, fruits) " +
            "values " +
            "(#{projectName},#{mainPeople},#{member},#{startTime},#{status},#{endTime},#{briInfo},#{fruits})")
    int insert(Project project);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<Project> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<Project> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<Project> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<Project> entities);

    /**
     * 修改数据
     *
     * @param project 实例对象
     * @return 影响行数
     */
    int update(Project project);

    /**
     * 通过主键删除数据
     *
     * @param projectId 主键
     * @return 影响行数
     */
    int deleteById(Integer projectId);

    /**
     * 分页查询
     * @param projectQuery
     * @return
     */
    List<Project> selectByPage(ProjectQuery projectQuery);


    void insertOrUpdate(Project project);
}

