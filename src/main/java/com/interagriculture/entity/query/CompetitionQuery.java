package com.interagriculture.entity.query;

import java.io.Serializable;

/**
 * @author 11 2024/11/10
 */
public class CompetitionQuery implements Serializable {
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
    private Integer pageNum;
    private Integer pageSize;
    private String orderBy;

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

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
