package com.serviciosrchamba.ec.paymentinitiationservice.application.service;

import com.serviciosrchamba.ec.api.model.PaymentOrder;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.GetPaymentOrderUseCase;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.port.PaymentOrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetPaymentOrderUseCaseImpl implements GetPaymentOrderUseCase {

    private final PaymentOrderRepositoryPort repository;

    @Override
    public PaymentOrder getById(String id) {

        return repository.getPaymentOrderById(id);
    }
}
