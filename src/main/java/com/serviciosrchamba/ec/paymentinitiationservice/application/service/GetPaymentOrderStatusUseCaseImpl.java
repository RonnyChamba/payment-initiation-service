package com.serviciosrchamba.ec.paymentinitiationservice.application.service;

import com.serviciosrchamba.ec.api.model.PaymentOrderStatusResponse;
import com.serviciosrchamba.ec.paymentinitiationservice.application.exception.NotFoundException;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.GetPaymentOrderStatusUseCase;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.port.PaymentOrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;


@Service
@RequiredArgsConstructor
public class GetPaymentOrderStatusUseCaseImpl implements GetPaymentOrderStatusUseCase {

    private final PaymentOrderRepositoryPort repository;

    @Override
    public PaymentOrderStatusResponse getStatus(String id) {
        var orderStatus = repository.getStatus(id);
        if (Objects.isNull(orderStatus)) {
            throw new NotFoundException(
                    String.format("Payment order with ID '%s' was not found.", id)
            );
        }
        return orderStatus;
    }
}
