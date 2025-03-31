package com.interagriculture.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.interagriculture.entity.JournalismMain;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * 一篇新闻的详细信息
 * @author 11 2024/11/14
 */
@Data
public class JournalismDetailVO implements Serializable {
    private static final long serialVersionUID = 483962698582834205L;
    /**
     * 主键id
     */
    private Integer id;
    /**
     * 新闻文章id
     */
    private Integer journalismId;
    /**
     * 新闻标题
     */
    private String title;
    /**
     * 新闻时间
     */
    private LocalDate time;
    /**
     * 新闻内容
     */
   private String mainBody;
    /**
     * 新闻类型
     */
    private String label;
}
