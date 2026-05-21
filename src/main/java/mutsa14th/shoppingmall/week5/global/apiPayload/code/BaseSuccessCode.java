package mutsa14th.shoppingmall.week5.global.apiPayload.code;


import org.springframework.http.HttpStatus;

public interface BaseSuccessCode {
    HttpStatus getHttpStatus();
    String getCode();
    String getMessage();
}