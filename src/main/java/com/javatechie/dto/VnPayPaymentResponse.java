package com.javatechie.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class VnPayPaymentResponse {
    private String code;
    private String message;
    private String data;

    public VnPayPaymentResponse(String code, String message, String data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static VnPayPaymentResponse success(String data) {
        return new VnPayPaymentResponse("00", "Success", data);
    }
}
