package com.interagriculture.mapper;

import com.github.pagehelper.Page;
import com.interagriculture.entity.Honor;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HonorMapper {

    /**
     * 荣誉分类查询
     * @param honor
     * @return
     */
    Page<Honor> pageQuery(Honor honor);
}
