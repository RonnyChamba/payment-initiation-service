package com.serviciosrchamba.ec.paymentinitiationservice.application.usecase;

import com.serviciosrchamba.ec.api.model.PaymentOrder;
import com.serviciosrchamba.ec.paymentinitiationservice.application.exception.NotFoundException;
import com.serviciosrchamba.ec.paymentinitiationservice.application.service.GetPaymentOrderUseCaseImpl;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class GetPaymentOrderUseCaseTest {

    @Mock
    private PaymentOrderRepositoryPort repository;

    @InjectMocks
    private GetPaymentOrderUseCaseImpl useCase;

    @Test
    void shouldGetPaymentOrderSuccessfully() {

        var paymentOrder = new PaymentOrder();
        paymentOrder.setRemittanceInformation("Factura 001-123");
        paymentOrder.setAmount(new BigDecimal("1000"));
        paymentOrder.setStatus(PaymentOrderStatus.PENDING.name());
        paymentOrder.setDebtorAccount("DEB123");
        paymentOrder.setCreditorAccount("CRED123");
        paymentOrder.setCurrency("USD");
        paymentOrder.setRequestedExecutionDate(OffsetDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE));

        when(repository.getPaymentOrderById(any(String.class))).thenReturn(paymentOrder);

        var retrieveOrder = useCase.getById(UUID.randomUUID().toString());

        assertNotNull(retrieveOrder);
        assertEquals(retrieveOrder.getStatus(), PaymentOrderStatus.PENDING.name());
        assertEquals(retrieveOrder.getDebtorAccount(), "DEB123");
        assertEquals(retrieveOrder.getCreditorAccount(), "CRED123");
        assertEquals(retrieveOrder.getCurrency(), "USD");
        assertNotNull(retrieveOrder.getRequestedExecutionDate());

        verify(repository).getPaymentOrderById(any(String.class));
    }

    @Test
    void shouldThrownNotFoundException() {

        var missingId = UUID.randomUUID().toString();
        when(repository.getPaymentOrderById(missingId)).thenReturn(null);

        var notFoundException = assertThrows(NotFoundException.class, () -> useCase.getById(missingId));
        assertNotNull(notFoundException);
        assertEquals( String.format("Payment order with ID '%s' was not found.", missingId), notFoundException.getMessage());
        verify(repository).getPaymentOrderById(any(String.class));
    }

}
