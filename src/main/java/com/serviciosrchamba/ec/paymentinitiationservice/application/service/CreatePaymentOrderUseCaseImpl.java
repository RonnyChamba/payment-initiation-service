package com.serviciosrchamba.ec.paymentinitiationservice.application.service;

import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequest;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationResponse;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.CreatePaymentOrderUseCase;
import org.springframework.stereotype.Service;

@Service
public class CreatePaymentOrderUseCaseImpl implements CreatePaymentOrderUseCase {

    @Override
    public PaymentOrderInitiationResponse create(PaymentOrderInitiationRequest request) {
        return null;
    }
}
