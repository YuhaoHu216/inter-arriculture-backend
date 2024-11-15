package com.interagriculture.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 11 2024/11/14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminInfo {
    private String session;
    private Integer account;
}
