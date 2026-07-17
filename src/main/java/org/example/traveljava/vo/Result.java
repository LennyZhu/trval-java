package org.example.traveljava.vo;

import lombok.Data;

@Data
public class Result<T> {
    public Boolean success;
    public Integer code;
    public String message;
    public T data;
    public String error;
    public String rawResponse;

    public static <T> Result<T> ok() {
        Result<T> result = new Result<>();
        result.setSuccess(true);
        result.setCode(200);
        result.setMessage("success");
        return result;
    }

    public static <T> Result<T> ok(T data) {
        Result<T> result = ok();
        result.setData(data);
        return result;
    }

    public static <T> Result<T> fail() {
        Result<T> result = new Result<>();
        result.setSuccess(false);
        result.setCode(500);
        result.setMessage("fail");
        return result;
    }

    public static <T> Result<T> fail(Integer code, String message) {
        Result<T> result = fail();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }

    public static <T> Result<T> error(String error, String rawResponse) {
        Result<T> result = new Result<>();
        result.setSuccess(false);
        result.setRawResponse(rawResponse);
        result.setError(error);
        return result;
    }
}
