package com.serviciosrchamba.ec.paymentinitiationservice.application.service;

import com.serviciosrchamba.ec.api.model.PaymentOrder;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.GetPaymentOrderUseCase;
import org.springframework.stereotype.Service;

@Service
public class GetPaymentOrderUseCaseImpl implements GetPaymentOrderUseCase {

    @Override
    public PaymentOrder getById(String id) {
        return null;
    }
}
