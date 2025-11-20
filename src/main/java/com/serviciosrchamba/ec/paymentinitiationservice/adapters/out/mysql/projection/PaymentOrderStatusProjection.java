package com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.projection;

import java.time.OffsetDateTime;

public interface PaymentOrderStatusProjection {

    String getPaymentOrderId();

    String getStatus();

    OffsetDateTime getLastUpdatedAt();
}
