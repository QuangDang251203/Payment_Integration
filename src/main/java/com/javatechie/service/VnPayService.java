package com.javatechie.service;

import org.springframework.stereotype.Service;

import com.javatechie.dto.VnPayPaymentRequest;
import com.javatechie.dto.VnPayPaymentResponse;
@Service
public interface VnPayService {
    VnPayPaymentResponse createPayment(VnPayPaymentRequest req) throws Exception;
}
