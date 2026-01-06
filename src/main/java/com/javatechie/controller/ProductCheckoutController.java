package com.javatechie.controller;

import com.javatechie.dto.ProductRequest;
import com.javatechie.dto.StripeResponse;
import com.javatechie.dto.VnPayPaymentRequest;
import com.javatechie.dto.VnPayPaymentResponse;
import com.javatechie.service.StripeService;
import com.javatechie.service.VnPayService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product/v1")
@RequiredArgsConstructor
public class ProductCheckoutController {

    private final StripeService stripeService;
    private final VnPayService vnPayService;

    @PostMapping("/checkout")
    public ResponseEntity<StripeResponse> checkoutProducts(@RequestBody ProductRequest productRequest) {
        StripeResponse stripeResponse = stripeService.checkoutProducts(productRequest);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(stripeResponse);
    }

    @PostMapping("/paymentWithVnPay")
    public VnPayPaymentResponse vnPayAjax(@RequestBody VnPayPaymentRequest req) throws Exception {
        // Controller giờ chỉ chuyển request xuống service và trả lại response
        return vnPayService.createPayment(req);
    }
}
