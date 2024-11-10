package com.interagriculture.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author 10 2024/10/23
 */
@Getter
@AllArgsConstructor
public enum GlobalStatusEnum {
     REQUEST_SUCCESS(200,"请求成功！");

     private Integer code;
     private String desc;


}
