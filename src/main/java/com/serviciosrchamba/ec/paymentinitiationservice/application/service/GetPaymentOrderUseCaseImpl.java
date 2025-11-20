package com.serviciosrchamba.ec.paymentinitiationservice.application.service;

import com.serviciosrchamba.ec.api.model.PaymentOrder;
import com.serviciosrchamba.ec.paymentinitiationservice.application.exception.NotFoundException;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.GetPaymentOrderUseCase;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.port.PaymentOrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class GetPaymentOrderUseCaseImpl implements GetPaymentOrderUseCase {

    private final PaymentOrderRepositoryPort repository;

    @Override
    public PaymentOrder getById(String id) {

        var order = repository.getPaymentOrderById(id);
        if (Objects.isNull(order)) {
            throw new NotFoundException(
                    String.format("Payment order with ID '%s' was not found.", id)
            );
        }
        return order;
    }
}
