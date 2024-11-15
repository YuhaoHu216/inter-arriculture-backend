package com.interagriculture.service;

import com.interagriculture.entity.JournalismMain;
import org.apache.ibatis.annotations.Select;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * (JournalismMain)表服务接口
 *
 * @author makejava
 * @since 2024-11-14 16:21:58
 */
public interface JournalismMainService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    JournalismMain queryById(Integer id);

    /**
     * 分页查询
     *
     * @param journalismMain 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<JournalismMain> queryByPage(JournalismMain journalismMain, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param journalismMain 实例对象
     * @return 实例对象
     */
    JournalismMain insert(JournalismMain journalismMain);

    /**
     * 修改数据
     *
     * @param journalismMain 实例对象
     * @return 实例对象
     */
    JournalismMain update(JournalismMain journalismMain);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);

    /**
     * 保存或更新正文
     */
    void saveOrUpdateMain(JournalismMain journalismMain, MultipartFile picture);


}
