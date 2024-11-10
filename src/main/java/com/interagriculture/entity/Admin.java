package com.interagriculture.entity;

import java.io.Serializable;

/**
 * (Admin)实体类
 *
 * @author makejava
 * @since 2024-11-09 17:58:00
 */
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


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAccount() {
        return account;
    }

    public void setAccount(Integer account) {
        this.account = account;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}

