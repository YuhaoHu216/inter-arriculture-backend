package com.interagriculture.entity;

import java.io.Serializable;

/**
 * (JournalismMain)实体类
 *
 * @author makejava
 * @since 2024-11-14 16:21:58
 */
public class JournalismMain implements Serializable {
    private static final long serialVersionUID = 683678018231497078L;
/**
     * 主键id
     */
    private Integer id;
/**
     * journalism主键id，外键，绑定对应的正文
     */
    private Integer journalismId;
/**
     * 部分正文
     */
    private String mainBody;
/**
     * 对应照片
     */
    private String picture;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getJournalismId() {
        return journalismId;
    }

    public void setJournalismId(Integer journalismId) {
        this.journalismId = journalismId;
    }

    public String getMainBody() {
        return mainBody;
    }

    public void setMainBody(String mainBody) {
        this.mainBody = mainBody;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

}

