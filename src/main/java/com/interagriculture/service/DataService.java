package com.interagriculture.service;

import com.interagriculture.common.PageResult;
import com.interagriculture.entity.Data;
import com.interagriculture.entity.query.DataQuery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

/**
 * (Data)表服务接口
 *
 * @author makejava
 * @since 2024-10-24 19:14:05
 */
public interface DataService {

    /**
     * 通过ID查询单条数据
     *
     * @param dataId 主键
     * @return 实例对象
     */
    Data queryById(Integer dataId);

    /**
     * 分页查询
     *
     * @param data 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<Data> queryByPage(Data data, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param data 实例对象
     * @return 实例对象
     */
    Data insert(Data data);

    /**
     * 修改数据
     *
     * @param data 实例对象
     * @return 实例对象
     */
    Data update(Data data);

    /**
     * 通过主键删除数据
     *
     * @param dataId 主键
     * @return 是否成功
     */
    boolean deleteById(Integer dataId);

    /**
     * 分页查询资料信息
     * @param dataQuery
     * @return
     */
    PageResult findByPage(DataQuery dataQuery);

    void saveOrUpdate(Data data);
}
