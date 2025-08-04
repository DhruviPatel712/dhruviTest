package com.example.dhruviTest.dhruviTest.ApiResponse;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@RequiredArgsConstructor
@Data
public class ApiResponse {


    public int status;

    public HttpStatus httpStatus;

    public Object data;

    public String message;

    public String path;

    public ApiResponse(int httpCode, HttpStatus httpStatus, Object data, String message, String path) {
        this.status=httpCode;
        this.httpStatus=httpStatus;
        this.data=data;
        this.message=message;
        this.path=path;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }
}
