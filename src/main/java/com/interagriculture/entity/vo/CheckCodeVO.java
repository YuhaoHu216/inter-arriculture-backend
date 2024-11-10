package com.interagriculture.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

/**
 * @author 11 2024/11/9
 */
@Data
@AllArgsConstructor
public class CheckCodeVO implements Serializable {
    private static final long serialVersionUID = 11L;

    private String image;
    private String key;

}
