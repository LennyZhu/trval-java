package org.example.traveljava.vo;

public class ResultCode {
    private String code;
    private String msg;

    // ========== 成功 ==========
    public static final int SUCCESS = 200;

    // ========== 客户端错误 ==========
    public static final int BAD_REQUEST = 400;
    public static final int UNAUTHORIZED = 401;
    public static final int FORBIDDEN = 403;
    public static final int NOT_FOUND = 404;
    public static final int METHOD_NOT_ALLOWED = 405;
    public static final int PARAM_INVALID = 422;

    // ========== 服务端错误 ==========
    public static final int INTERNAL_ERROR = 500;
    public static final int SERVICE_UNAVAILABLE = 503;

    // ========== 业务错误 ==========
    public static final int LLM_CALL_FAILED = 1001;
    public static final int JSON_PARSE_FAILED = 1002;
    public static final int SSE_SEND_FAILED = 1003;

    // ========== 消息常量 ==========
    public static final String MSG_SUCCESS = "success";
    public static final String MSG_FAIL = "fail";
    public static final String MSG_BAD_REQUEST = "请求参数有误";
    public static final String MSG_INTERNAL_ERROR = "服务器内部错误";
    public static final String MSG_NOT_FOUND = "资源不存在";

     ResultCode(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public String getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}
