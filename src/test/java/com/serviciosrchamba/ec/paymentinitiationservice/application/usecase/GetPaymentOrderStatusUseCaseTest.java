package com.serviciosrchamba.ec.paymentinitiationservice.application.usecase;

import com.serviciosrchamba.ec.api.model.PaymentOrder;
import com.serviciosrchamba.ec.api.model.PaymentOrderStatusResponse;
import com.serviciosrchamba.ec.paymentinitiationservice.application.exception.NotFoundException;
import com.serviciosrchamba.ec.paymentinitiationservice.application.service.GetPaymentOrderStatusUseCaseImpl;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.model.PaymentOrderStatus;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.port.PaymentOrderRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetPaymentOrderStatusUseCaseTest {

    @Mock
    private PaymentOrderRepositoryPort repository;

    @InjectMocks
    private GetPaymentOrderStatusUseCaseImpl useCase;

    @Test
    void shouldGetPaymentOrderSuccessfully() {

        var missingId = UUID.randomUUID().toString();
        var paymentResponse = new PaymentOrderStatusResponse();
        paymentResponse.setPaymentOrderId(missingId);
        paymentResponse.setStatus(PaymentOrderStatus.PENDING.name());
        paymentResponse.setLastUpdatedAt(OffsetDateTime.now());

        when(repository.getStatus(any(String.class))).thenReturn(paymentResponse);

        var retrieveOrderStatus = useCase.getStatus(missingId);

        assertNotNull(retrieveOrderStatus);
        assertEquals(retrieveOrderStatus.getPaymentOrderId(), missingId);
        assertEquals(retrieveOrderStatus.getStatus(), PaymentOrderStatus.PENDING.name());
        assertNotNull(retrieveOrderStatus.getLastUpdatedAt());
        verify(repository).getStatus(any(String.class));
    }

    @Test
    void shouldThrownNotFoundException() {

        var missingId = UUID.randomUUID().toString();
        when(repository.getStatus(missingId)).thenReturn(null);

        var notFoundException = assertThrows(NotFoundException.class, () -> useCase.getStatus(missingId));
        assertNotNull(notFoundException);
        assertEquals( String.format("Payment order with ID '%s' was not found.", missingId), notFoundException.getMessage());
        verify(repository).getStatus(any(String.class));
    }
}
