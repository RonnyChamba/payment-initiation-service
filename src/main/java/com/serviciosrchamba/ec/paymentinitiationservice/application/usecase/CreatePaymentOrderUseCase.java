package com.serviciosrchamba.ec.paymentinitiationservice.application.usecase;

import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequest;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationResponse;

public interface CreatePaymentOrderUseCase {
    PaymentOrderInitiationResponse create(PaymentOrderInitiationRequest request);
}
