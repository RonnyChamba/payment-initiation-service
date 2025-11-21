package com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.entity;


import com.serviciosrchamba.ec.paymentinitiationservice.domain.model.PaymentOrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "payment_order", indexes = {
        @Index(name = "idx_payment_order_external", columnList = "external_reference_id")
})
@Getter
@Setter
public class PaymentOrderEntity {

    @Id
    @Column(name = "id", length = 36)
    private String paymentOrderId;

    @Column(name = "external_reference_id", length = 100, nullable = false)
    private String externalReference;

    @Column(name = "debtor_account", length = 50, nullable = false)
    private String debtorAccount;

    @Column(name = "creditor_account", length = 50, nullable = false)
    private String creditorAccount;

    @Column(name = "amount", precision = 18, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name = "currency", length = 3, nullable = false)
    private String currency;

    @Column(name = "remittance_info", length = 255)
    private String remittanceInformation;

    @Column(name = "execution_date")
    private LocalDate requestedExecutionDate;

    @Column(name = "status", length = 50, nullable = false)
    private String status;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "last_updated_at")
    private OffsetDateTime lastUpdatedAt;

    @PrePersist
    public void prePersist() {
        paymentOrderId = Objects.isNull(paymentOrderId)
                ? UUID.randomUUID().toString()
                : paymentOrderId;
        status = PaymentOrderStatus.PENDING.name();
        createdAt = OffsetDateTime.now();
    }
}
