package com.interagriculture.mapper;

import com.interagriculture.entity.UserInfo;
import com.interagriculture.entity.query.UserInfoQuery;
import org.apache.ibatis.annotations.*;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * (UserInfo)表数据库访问层
 *
 * @author makejava
 * @since 2024-10-23 17:20:18
 */
@Mapper
public interface UserInfoMapper {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    UserInfo queryById(@Param("id") Integer id);

    /**
     * 查询指定行数据
     *
     * @param userInfo 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<UserInfo> queryAllByLimit(UserInfo userInfo, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param userInfo 查询条件
     * @return 总行数
     */
    long count(UserInfo userInfo);

    /**
     * 新增数据
     *
     * @param userInfo 实例对象
     * @return 影响行数
     */
    int insertOrUpdate(UserInfo userInfo);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<UserInfo> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<UserInfo> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<UserInfo> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<UserInfo> entities);

    /**
     * 修改数据
     *
     * @param userInfo 实例对象
     * @return 影响行数
     */
    int update(UserInfo userInfo);

    /**
     * 通过主键删除数据
     *
     * @param userId 主键
     * @return 影响行数
     */
    int deleteById(Integer userId);

    List<UserInfo> selectByPage(UserInfoQuery userInfoQuery);

    @Update("update user_info set picture = #{picture} where id = #{id}")
    void updateByUserId(UserInfo userInfo);

    @Select("select * from user_info where id = #{id}")
    UserInfo selectById(Integer id);

    /**
     * 单条数据的新增
     * @param userInfo
     */
    @Insert("insert into user_info(student_id, name, specialty, email, picture, blog, direction, bri_info, position, achievements_num, attend_time, sex, grade) " +
            "values " +
            "(#{studentId},#{name},#{specialty},#{email},#{picture},#{blog},#{direction},#{briInfo},#{position},#{achievementsNum},#{attendTime},#{sex},#{grade})")
    void insertUserInfo(UserInfo userInfo);

    /**
     * 单条数据的修改
     * @param userInfo
     */
    @Update("update user_info set name = #{name},specialty = #{specialty},email = #{email},picture = #{picture}," +
            "blog = #{blog},direction = #{direction},bri_info = #{briInfo},position = #{position},achievements_num = #{achievementsNum}," +
            "attend_time = #{attendTime},sex = #{sex},grade = #{grade} where id = #{id}")
    void updateUserInfo(UserInfo userInfo);
}

