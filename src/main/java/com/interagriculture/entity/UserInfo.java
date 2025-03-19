package com.interagriculture.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.checker.units.qual.A;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * (UserInfo)实体类
 *
 * @author makejava
 * @since 2024-10-23 17:20:19
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInfo implements Serializable {
    private static final long serialVersionUID = -44478778920504655L;
    private Integer id;

/**
     * 用户id，学生填学号
     */
    @NotNull
    private Integer studentId;
/**
     * 姓名
     */
    @NotEmpty
    private String name;
/**
     * 专业：物联网2022
     */
    private String specialty;
/**
     * 邮箱
     */
    private String email;

/**
     * 图片
     */
    private String picture;
/**
     * 博客地址
     */
    private String blog;
/**
     * 学习方向
     */
    private String direction;
    /**
     * 简介
     */
    private String briInfo;
    /**
     * 职位
     */
    private String position;
    /**
     * 成果数
     */
    private Integer achievementsNum;
    /**
     * 加入时间
     */
    private LocalDate attendTime;
    /**
     * 性别
     */
    private Integer sex;
    /**
     * 年级
     */
    private Integer grade;
    /**
     * 不需要的字段,防报错
     */
    //TODO 早晚给你找出来
    private String qq;


}

