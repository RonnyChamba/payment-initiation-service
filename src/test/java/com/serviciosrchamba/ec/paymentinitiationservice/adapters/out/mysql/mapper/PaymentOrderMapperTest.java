package com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.mapper;

import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequest;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequestDebtorAccount;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequestInstructedAmount;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class PaymentOrderMapperTest {

    private final IOrderMapper mapper = IOrderMapper.INSTANCE;

    @Test
    void shouldMapRequestToEntity() {
        var request = new PaymentOrderInitiationRequest();
        request.setExternalReference("EXT123");
        request.setDebtorAccount(new PaymentOrderInitiationRequestDebtorAccount("DEB123"));
        request.setCreditorAccount(new PaymentOrderInitiationRequestDebtorAccount("CRED123"));
        request.setInstructedAmount(new PaymentOrderInitiationRequestInstructedAmount(100.0, "USD"));
        request.setRemittanceInformation("Factura 001-123");
        request.setRequestedExecutionDate(LocalDate.now());

        var entity = mapper.toPaymentOrder(request);

        assertThat(entity).isNotNull();
        assertThat(entity.getExternalReference()).isEqualTo("EXT123");
        assertThat(entity.getAmount()).isEqualTo(new BigDecimal("100.0"));
        assertThat(entity.getCurrency()).isEqualTo("USD");
        assertThat(entity.getRemittanceInformation()).isEqualTo("Factura 001-123");
        assertThat(entity.getDebtorAccount()).isEqualTo("DEB123");
        assertThat(entity.getCreditorAccount()).isEqualTo("CRED123");
    }
}
