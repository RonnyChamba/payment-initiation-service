package com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.repository;

import com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.entity.PaymentOrderEntity;
import com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.projection.PaymentOrderStatusProjection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentOrderJpaRepository extends JpaRepository<PaymentOrderEntity, String> {

    Optional<PaymentOrderStatusProjection> findByPaymentOrderId(String paymentOrderId);
}
