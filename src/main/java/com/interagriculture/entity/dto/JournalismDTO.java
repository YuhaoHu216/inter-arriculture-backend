package com.interagriculture.entity.dto;


import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author HYH
 * 管理端修改新闻信息的DTO
 */
@Data
public class JournalismDTO {
    /**
     * 新闻的唯一标识id
     */
    private Integer id;
    /**
     * 新闻的标题
     */
    private String title;
    /**
     * 新闻的发布时间
     */
    private LocalDate time;
    /**
     * 新闻的内容
     */
    private String mainBody;
    /**
     * 新闻标注
     */
    private String label;
}
