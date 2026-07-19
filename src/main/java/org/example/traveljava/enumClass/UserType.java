package org.example.traveljava.enumClass;

import lombok.Getter;

@Getter
public enum UserType {
    NORMAL(1, "普通用户"),
    ADMIN(2, "管理员");

    private final int code;
    private final String displayName;

    UserType(int code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }

    public static String getDisplayName(int code) {
        for (UserType type : values()) {
            if (type.code == code) {
                return type.displayName;
            }
        }
        return "未知";
    }
}
