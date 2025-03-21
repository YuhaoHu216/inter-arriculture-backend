package com.interagriculture.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.sf.jsqlparser.expression.DateTimeLiteralExpression;


import java.time.LocalDate;
import java.util.Date;
import java.io.Serializable;

/**
 * (Project)实体类
 *
 * @author makejava
 * @since 2024-10-24 19:13:41
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Project implements Serializable {
    private static final long serialVersionUID = -55079402460361355L;
/**
     * 自增项目id
     */
    private Integer projectId;
/**
     * 项目名
     */
    private String projectName;
/**
     * 主研人名字
     */
    private String mainPeople;
/**
     * 团队成员名字
     */
    private String member;
/**
     * 开始时间
     */
    private LocalDate startTime;
/**
     * 项目状态 0：进行中 1：已结题 2：已获奖
     */
    private Integer status;
/**
     * 结束时间
     */
    private LocalDate endTime;
    /**
     * 项目简介
     */
    private String briInfo;
    /**
     * 成果
     */
    private String fruits;




}

