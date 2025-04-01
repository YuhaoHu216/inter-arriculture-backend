package com.interagriculture.entity;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Dfw {
    /**
     * 唯一标识自增主键
     */
    private Integer id;
    /**
     *  届次
     */
    private  Integer session;
    /**
     *  日期
     */
    private LocalDate time;
    // 资本家
    private String top;
    // 资本家的钱
    private String topMoney;
    // 最穷之人
    private String last;
    // 最穷的人的钱
    private String lastMoney;
    // 备注
    private String remark;
}
