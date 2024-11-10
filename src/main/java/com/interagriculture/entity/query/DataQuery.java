package com.interagriculture.entity.query;

import java.io.Serializable;

/**
 * @author 11 2024/11/10
 */
public class DataQuery implements Serializable {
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
