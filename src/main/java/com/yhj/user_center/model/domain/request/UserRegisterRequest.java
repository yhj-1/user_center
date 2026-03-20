package com.yhj.user_center.model.domain.request;


import lombok.Data;

import java.io.Serializable;
@Data
// 用户注册请求体
public class UserRegisterRequest implements Serializable {
    private static final long serialVersionUID = 1L;
    private String userAccount;
    private String userPassword;
    private String checkPassword;
}
