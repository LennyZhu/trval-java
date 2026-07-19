package org.example.traveljava.enumClass;

import lombok.Getter;

@Getter
public enum UserStatus {
    DISABLED(0, "禁用"),
    NORMAL(1, "正常");

    private final int code;
    private final String displayName;

    UserStatus(int code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }

    public static String getDisplayName(int code) {
        for (UserStatus status : values()) {
            if (status.code == code) {
                return status.displayName;
            }
        }
        return "未知";
    }
}
