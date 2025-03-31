package com.interagriculture.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.io.Serializable;

/**
 * (Journalism)实体类
 *
 * @author makejava
 * @since 2024-11-14 15:52:14
 */
@Data
public class Journalism implements Serializable {
    private static final long serialVersionUID = 483962698582834205L;
/**
     * 主键id
     */
    private Integer id;
/**
     * 新闻标题
     */
    private String title;
/**
     * 新闻发布时间
     */
    private LocalDate time;
/**
     * 新闻标注
     */
    private String label;




}

