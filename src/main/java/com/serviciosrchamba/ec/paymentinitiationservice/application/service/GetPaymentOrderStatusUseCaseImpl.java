package com.serviciosrchamba.ec.paymentinitiationservice.application.service;

import com.serviciosrchamba.ec.api.model.PaymentOrderStatusResponse;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.GetPaymentOrderStatusUseCase;
import org.springframework.stereotype.Service;


@Service
public class GetPaymentOrderStatusUseCaseImpl implements GetPaymentOrderStatusUseCase {

    @Override
    public PaymentOrderStatusResponse getStatus(String id) {
        return null;
    }
}
