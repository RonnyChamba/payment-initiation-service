package com.serviciosrchamba.ec.paymentinitiationservice.application.usecase;

import com.serviciosrchamba.ec.api.model.PaymentOrderStatusResponse;

public interface GetPaymentOrderStatusUseCase {
    PaymentOrderStatusResponse getStatus(String id);
}
