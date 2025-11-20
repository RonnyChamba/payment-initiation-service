package com.serviciosrchamba.ec.paymentinitiationservice.application.usecase;

import com.serviciosrchamba.ec.api.model.*;
import com.serviciosrchamba.ec.paymentinitiationservice.application.service.CreatePaymentOrderUseCaseImpl;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.model.PaymentOrderStatus;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.port.PaymentOrderRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreatePaymentOrderUseCaseTest {


    @Mock
    private PaymentOrderRepositoryPort repository;

    @InjectMocks
    private CreatePaymentOrderUseCaseImpl useCase;

    @Test
    void shouldCreatePaymentOrderSuccessfully() {

        var request = new PaymentOrderInitiationRequest();
        request.setExternalReference("EXT123");
        request.setDebtorAccount(new PaymentOrderInitiationRequestDebtorAccount("DEB123"));
        request.setCreditorAccount(new PaymentOrderInitiationRequestDebtorAccount("CRED123"));
        request.setInstructedAmount(new PaymentOrderInitiationRequestInstructedAmount(100.0, "USD"));
        request.setRemittanceInformation("Factura 001-123");
        request.setRequestedExecutionDate(LocalDate.now());

        var savedOrder = new PaymentOrderInitiationResponse();
        savedOrder.setPaymentOrderId(UUID.randomUUID().toString());
        savedOrder.setStatus(PaymentOrderStatus.PENDING.name());

        when(repository.createPaymentOrder(any(PaymentOrderInitiationRequest.class))).thenReturn(savedOrder);

        PaymentOrderInitiationResponse response = useCase.create(request);

        assertThat(response).isNotNull();
        assertThat(response.getStatus()).isEqualTo("PENDING");

        // verify repository interaction
        verify(repository).createPaymentOrder(any(PaymentOrderInitiationRequest.class));
    }
}
