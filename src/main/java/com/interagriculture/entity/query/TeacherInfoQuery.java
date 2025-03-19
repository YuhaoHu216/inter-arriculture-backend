package com.interagriculture.entity.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.checker.units.qual.A;

import java.io.Serializable;

/**
 * @author 11 2024/11/14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherInfoQuery implements Serializable {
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
     * 邮箱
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
    private Integer pageNum;
    private Integer pageSize;
    private String orderBy;


}
