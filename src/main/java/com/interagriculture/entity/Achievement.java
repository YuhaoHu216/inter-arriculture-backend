package com.interagriculture.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * (Achievement)实体类
 *
 * @author makejava
 * @since 2024-10-24 19:14:25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Achievement implements Serializable {
    private static final long serialVersionUID = 965172599933480053L;

    private Integer id;
/**
     * 人员名
     */
    private String members;
/**
     * 期刊名或专利名
     */
    private String achievementName;
/**
     * 影响因子
     */
    private String impactFactor;
/**
     * 类型或专利
     */
    private String type;
    /**
     * 摘要
     */
    private String digest;
    /**
     * 日期
     */
    private LocalDate date;
    /**
     * 用户id 防止报错
     */
    // TODO 以后做管理端再给你删了
    private Integer userId;


}

