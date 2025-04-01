package com.interagriculture.service;

import com.interagriculture.entity.Dfw;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DfwService {
    /**
     * 获取所有信息
     * @return
     */
    List<Dfw> getAll();

    /**
     * 新增或修改信息
     * @param dfw
     */
    void saveOrUpdate(Dfw dfw);

    /**
     * 删除一条信息
     * @param id
     */
    void delete(Integer id);
}
