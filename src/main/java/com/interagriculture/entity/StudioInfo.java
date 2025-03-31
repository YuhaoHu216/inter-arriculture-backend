package com.interagriculture.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * (StudioInfo)实体类
 *
 * @author makejava
 * @since 2024-10-24 19:13:18
 */
@Data
public class StudioInfo implements Serializable {
    private static final long serialVersionUID = -85464252850513180L;
/**
     * 自增id
     */
    private Integer id;
/**
     * 简介类型
     */
    private String type;
    /**
     * 内容
     */
    private String content;
    /**
     * 备注
     */
    private String remark;



}

