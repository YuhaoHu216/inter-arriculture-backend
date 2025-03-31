package com.interagriculture.service;

import com.interagriculture.common.PageResult;
import com.interagriculture.entity.Journalism;
import com.interagriculture.entity.dto.JournalismDTO;
import com.interagriculture.entity.vo.JournalismDetailVO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

/**
 * (Journalism)表服务接口
 *
 * @author makejava
 * @since 2024-11-14 15:52:14
 */
public interface JournalismService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Journalism queryById(Integer id);

    /**
     * 分页查询
     *
     * @param journalism 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<Journalism> queryByPage(Journalism journalism, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param journalism 实例对象
     * @return 实例对象
     */
    Journalism insert(Journalism journalism);

    /**
     * 修改数据
     *
     * @param journalism 实例对象
     * @return 实例对象
     */
    Journalism update(Journalism journalism);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    void deleteById(Integer id);

    void saveOrUpdate(JournalismDTO journalismDTO);

    /**
     * 无条件查询新闻
     * @return
     */
    List<Journalism> queryJournalismByPage();


    /**
     * 查询新闻详情
     * @param id
     * @return
     */
    JournalismDetailVO queryDetailJournalismById(Integer id);
}
