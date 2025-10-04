package com.resturent.savorDelights.Model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.io.Serial;
import java.io.Serializable;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseModel implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private int code;
    private String status;
    private Object date;
    private String message;

    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Integer totalPages;

    public ResponseModel(HttpStatus status, Object data, String message) {
        this.code = status.value();
        this.status = status.getReasonPhrase();
        this.date = data;
        this.message = message;
    }

    public ResponseModel(HttpStatus status, Object data, String message, Integer pageNumber, Integer pageSize, Long totalElements, Integer totalPages) {
        this.code = status.value();
        this.status = status.getReasonPhrase();
        this.date = data;
        this.message = message;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
    }
}
