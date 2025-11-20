package com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentOrderJpaRepository extends JpaRepository<PaymentOrderEntity, String> {
}
