package com.interagriculture.entity;

import java.io.Serializable;

/**
 * (Competition)实体类
 *
 * @author makejava
 * @since 2024-10-24 19:14:15
 */
public class Competition implements Serializable {
    private static final long serialVersionUID = -25805448069840662L;
/**
     * 自增id
     */
    private Integer id;
/**
     * 比赛名字
     */
    private String competitionName;
/**
     * 比赛结果
     */
    private String achievement;
/**
     * 参与者
     */
    private String participant;
/**
     * 参加时间
     */
    private String attendTime;
/**
     * 比赛图片
     */
    private String picture;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCompetitionName() {
        return competitionName;
    }

    public void setCompetitionName(String competitionName) {
        this.competitionName = competitionName;
    }

    public String getAchievement() {
        return achievement;
    }

    public void setAchievement(String achievement) {
        this.achievement = achievement;
    }

    public String getParticipant() {
        return participant;
    }

    public void setParticipant(String participant) {
        this.participant = participant;
    }

    public String getAttendTime() {
        return attendTime;
    }

    public void setAttendTime(String attendTime) {
        this.attendTime = attendTime;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

}

