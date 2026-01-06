package com.javatechie.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VnPayPaymentRequest {
    private long amount;
    private String bankCode;
    private String locate;
}
