package com.interagriculture.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Honor {

    /**
     *  自增id,唯一标识
     */
    private Long id;
    /**
     *  获奖标题
     */
    private String title;
    /**
     * 获奖类型
     */
    private String type;
    /**
     * 获奖时间
     */
    private LocalDate time;
    /**
     * 获奖人
     */
    private String winners;
    /**
     * 简介
     */
    private String briInfo;
    /**
     * 图片
     */
    private String image;

}
