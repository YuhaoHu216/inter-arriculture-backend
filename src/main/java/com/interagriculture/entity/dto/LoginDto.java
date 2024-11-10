package com.interagriculture.entity.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author 11 2024/11/9
 */
@Data
public class LoginDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String account;
    private String password;
    private String checkCodeKey;
    private String checkCode;

}
