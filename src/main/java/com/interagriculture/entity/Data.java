package com.interagriculture.entity;

import java.io.Serializable;

/**
 * (Data)实体类
 *
 * @author makejava
 * @since 2024-10-24 19:14:05
 */
public class Data implements Serializable {
    private static final long serialVersionUID = 261307993332745513L;
/**
     * 自增id
     */
    private Integer dataId;
/**
     * 资料名字
     */
    private String dataName;
/**
     * 资料外链
     */
    private String outsideChain;
/**
     * 资料基本信息
     */
    private String dataInfo;
/**
     * 资料类型：1：深度学习 2：后端 3：前端
     */
    private Integer type;


    public Integer getDataId() {
        return dataId;
    }

    public void setDataId(Integer dataId) {
        this.dataId = dataId;
    }

    public String getDataName() {
        return dataName;
    }

    public void setDataName(String dataName) {
        this.dataName = dataName;
    }

    public String getOutsideChain() {
        return outsideChain;
    }

    public void setOutsideChain(String outsideChain) {
        this.outsideChain = outsideChain;
    }

    public String getDataInfo() {
        return dataInfo;
    }

    public void setDataInfo(String dataInfo) {
        this.dataInfo = dataInfo;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

}

