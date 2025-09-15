package org.example.domain;

import lombok.Data;

@Data
public class AjaxResponse {
    private String message;
    private Object data;
    private Integer code;

    public AjaxResponse(String message, Object data, Integer code) {
        this.message = message;
        this.data = data;
        this.code = code;
    }

}
