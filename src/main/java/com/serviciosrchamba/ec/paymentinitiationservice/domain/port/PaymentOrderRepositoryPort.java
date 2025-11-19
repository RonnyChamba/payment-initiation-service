package com.serviciosrchamba.ec.paymentinitiationservice.domain.port;

import com.serviciosrchamba.ec.api.model.PaymentOrder;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequest;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationResponse;
import com.serviciosrchamba.ec.api.model.PaymentOrderStatusResponse;

public interface PaymentOrderRepositoryPort {

    PaymentOrderInitiationResponse createPaymentOrder(PaymentOrderInitiationRequest request);

    PaymentOrder getPaymentOrderById(String id);

    PaymentOrderStatusResponse getStatus(String id);
}
