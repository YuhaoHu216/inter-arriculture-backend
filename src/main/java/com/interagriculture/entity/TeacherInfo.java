package com.interagriculture.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.checker.units.qual.N;

import java.io.Serializable;

/**
 * (TeacherInfo)实体类
 *
 * @author makejava
 * @since 2024-11-13 22:08:27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherInfo implements Serializable {
    private static final long serialVersionUID = 660703851085157537L;
/**
     * 主键id
     */
    private Integer teacherId;
/**
     * 指导老师
     */
    private String teacherName;
/**
     * 头衔
     */
    private String title;
/**
     * 基本信息
     */
    private String email;
/**
     * 照片 图片
     */
    private String picture;

    /**
     * 研究方向
     */
    private String research;

    /**
     * 办公室地址
     */
    private String office;




}

