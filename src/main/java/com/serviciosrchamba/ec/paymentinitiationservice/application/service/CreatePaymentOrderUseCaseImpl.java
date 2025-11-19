package com.serviciosrchamba.ec.paymentinitiationservice.application.service;

import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequest;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationResponse;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.CreatePaymentOrderUseCase;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.port.PaymentOrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreatePaymentOrderUseCaseImpl implements CreatePaymentOrderUseCase {

    private final PaymentOrderRepositoryPort repository;

    @Override
    public PaymentOrderInitiationResponse create(PaymentOrderInitiationRequest request) {
        return repository.createPaymentOrder(request);
    }
}
