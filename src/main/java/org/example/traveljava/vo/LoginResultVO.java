package org.example.traveljava.vo;

import lombok.Data;

@Data
public class LoginResultVO {
    private UserInfoVO userInfo;
    private String token;
    private String roleType;
}
