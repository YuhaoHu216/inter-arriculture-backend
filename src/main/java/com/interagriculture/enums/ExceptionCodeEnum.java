package com.interagriculture.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author 11 2024/11/9
 */
@Getter
@AllArgsConstructor
public enum ExceptionCodeEnum {

    USER_NOT_EXIST(200,"用户不存在"),
    ERROR_REQUEST(400,"请求错误"),
    ERROR_CHECK_CODE(401,"验证码错误"),
    ERROR_LOGIN(505,"账号或密码错误");

    private Integer code;
    private String message;

}
