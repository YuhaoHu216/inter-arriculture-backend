package com.interagriculture.entity.query;

import java.io.Serializable;

/**
 * @author 10 2024/10/25
 */
public class AchievementQuery implements Serializable {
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
     private Integer pageNum ;
     private Integer pageSize ;
     private  static String orderBy = "user_id desc";


     public Integer getId() {
          return id;
     }

     public void setId(Integer id) {
          this.id = id;
     }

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
