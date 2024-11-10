package com.interagriculture.entity;

import java.util.Date;
import java.io.Serializable;

/**
 * (Project)实体类
 *
 * @author makejava
 * @since 2024-10-24 19:13:41
 */
public class Project implements Serializable {
    private static final long serialVersionUID = -55079402460361355L;
/**
     * 自增项目id
     */
    private Integer projectId;
/**
     * 项目名
     */
    private String projectName;
/**
     * 主研人名字
     */
    private String mainPeople;
/**
     * 团队成员名字
     */
    private String member;
/**
     * 开始时间
     */
    private Date startTime;
/**
     * 项目状态 0：进行中 1：已结题 2：已获奖
     */
    private Integer status;
/**
     * 结束时间
     */
    private Date endTime;


    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getMainPeople() {
        return mainPeople;
    }

    public void setMainPeople(String mainPeople) {
        this.mainPeople = mainPeople;
    }

    public String getMember() {
        return member;
    }

    public void setMember(String member) {
        this.member = member;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

}

