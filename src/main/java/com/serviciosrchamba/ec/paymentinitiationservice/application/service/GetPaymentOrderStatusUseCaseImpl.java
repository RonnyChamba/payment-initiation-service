package com.serviciosrchamba.ec.paymentinitiationservice.application.service;

import com.serviciosrchamba.ec.api.model.PaymentOrderStatusResponse;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.GetPaymentOrderStatusUseCase;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.port.PaymentOrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class GetPaymentOrderStatusUseCaseImpl implements GetPaymentOrderStatusUseCase {

    private final PaymentOrderRepositoryPort repository;

    @Override
    public PaymentOrderStatusResponse getStatus(String id) {
        return repository.getStatus(id);
    }
}
