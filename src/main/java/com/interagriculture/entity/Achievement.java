package com.interagriculture.entity;

import java.io.Serializable;

/**
 * (Achievement)实体类
 *
 * @author makejava
 * @since 2024-10-24 19:14:25
 */
public class Achievement implements Serializable {
    private static final long serialVersionUID = 965172599933480053L;

    private Integer id;
/**
     * 学号
     */
    private Integer userId;
/**
     * 期刊名或专利名
     */
    private String achievementName;
/**
     * 影响因子
     */
    private String impactFactor;
/**
     * 类型或专利
     */
    private String type;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getAchievementName() {
        return achievementName;
    }

    public void setAchievementName(String achievementName) {
        this.achievementName = achievementName;
    }

    public String getImpactFactor() {
        return impactFactor;
    }

    public void setImpactFactor(String impactFactor) {
        this.impactFactor = impactFactor;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}

