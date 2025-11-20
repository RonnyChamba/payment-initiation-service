package com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.adapter;

import com.serviciosrchamba.ec.api.model.PaymentOrder;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequest;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationResponse;
import com.serviciosrchamba.ec.api.model.PaymentOrderStatusResponse;
import com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.mapper.IOrderMapper;
import com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.repository.PaymentOrderJpaRepository;
import com.serviciosrchamba.ec.paymentinitiationservice.domain.port.PaymentOrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PaymentOrderRepositoryAdapter implements PaymentOrderRepositoryPort {

    private final PaymentOrderJpaRepository jpa;

    @Override
    public PaymentOrderInitiationResponse createPaymentOrder(PaymentOrderInitiationRequest request) {
        var entitySaved = jpa.save(IOrderMapper.INSTANCE.toPaymentOrder(request));
        return IOrderMapper.INSTANCE.toPaymentOrderResponse(entitySaved);
    }

    @Override
    public PaymentOrder getPaymentOrderById(String id) {
        return jpa.findById(id)
                .map(IOrderMapper.INSTANCE::toDTOResponse)
                .orElse(null);
    }

    @Override
    public PaymentOrderStatusResponse getStatus(String id) {
        return jpa.findByPaymentOrderId(id)
                .map(IOrderMapper.INSTANCE::toStatusResponse)
                .orElse(null);
    }
}
