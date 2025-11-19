package com.serviciosrchamba.ec.paymentinitiationservice.adapters.in.rest;

import com.serviciosrchamba.ec.api.PaymentInitiationApi;
import com.serviciosrchamba.ec.api.model.PaymentOrder;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequest;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationResponse;
import com.serviciosrchamba.ec.api.model.PaymentOrderStatusResponse;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.CreatePaymentOrderUseCase;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.GetPaymentOrderStatusUseCase;
import com.serviciosrchamba.ec.paymentinitiationservice.application.usecase.GetPaymentOrderUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PaymentOrderController implements PaymentInitiationApi {

    private final CreatePaymentOrderUseCase createPaymentOrderUseCase;
    private final GetPaymentOrderUseCase getPaymentOrderUseCase;
    private final GetPaymentOrderStatusUseCase getPaymentOrderStatusUseCase;

    @Override
    public ResponseEntity<PaymentOrderInitiationResponse> createPaymentOrder(PaymentOrderInitiationRequest paymentOrderInitiationRequest) {
        final var response =
                createPaymentOrderUseCase.create(paymentOrderInitiationRequest);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(response);
    }

    @Override
    public ResponseEntity<PaymentOrder> getPaymentOrderById(String id) {
        return ResponseEntity.ok(getPaymentOrderUseCase.getById(id));
    }

    @Override
    public ResponseEntity<PaymentOrderStatusResponse> getPaymentOrderStatus(String id) {
        return ResponseEntity.ok(getPaymentOrderStatusUseCase.getStatus(id));
    }
}
