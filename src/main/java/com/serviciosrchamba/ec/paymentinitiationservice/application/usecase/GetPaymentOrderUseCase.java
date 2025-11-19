package com.serviciosrchamba.ec.paymentinitiationservice.application.usecase;

import com.serviciosrchamba.ec.api.model.PaymentOrder;

public interface GetPaymentOrderUseCase {
    PaymentOrder getById(String id);
}
