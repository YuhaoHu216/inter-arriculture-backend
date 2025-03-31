package com.interagriculture.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * (Admin)实体类
 *
 * @author makejava
 * @since 2024-11-09 17:58:00
 */
@Data
public class Admin implements Serializable {
    private static final long serialVersionUID = 962729714631042026L;
/**
     * 主键id
     */
    private Integer id;
/**
     * 账号
     */
    private Integer account;
/**
     * 密码
     */
    private String password;




}

