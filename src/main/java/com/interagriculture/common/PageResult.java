package com.interagriculture.common;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * @author 10 2024/10/23
 */
@Data
@AllArgsConstructor
public class PageResult {
     //总条数
     private long count;
     private List records;

}
