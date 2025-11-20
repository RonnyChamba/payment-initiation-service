package com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.mapper;

import com.serviciosrchamba.ec.api.model.PaymentOrder;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationRequest;
import com.serviciosrchamba.ec.api.model.PaymentOrderInitiationResponse;
import com.serviciosrchamba.ec.api.model.PaymentOrderStatusResponse;
import com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.entity.PaymentOrderEntity;
import com.serviciosrchamba.ec.paymentinitiationservice.adapters.out.mysql.projection.PaymentOrderStatusProjection;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface IOrderMapper {

    IOrderMapper INSTANCE = Mappers.getMapper(IOrderMapper.class);

    @Mapping(target = "debtorAccount", source = "debtorAccount.iban")
    @Mapping(target = "creditorAccount", source = "creditorAccount.iban")
    @Mapping(target = "amount", source = "instructedAmount.amount")
    @Mapping(target = "currency", source = "instructedAmount.currency")
    PaymentOrderEntity toPaymentOrder(PaymentOrderInitiationRequest request);


    @Mapping(target = "paymentOrderId", source = "paymentOrderId")
    PaymentOrderInitiationResponse toPaymentOrderResponse(PaymentOrderEntity request);

    PaymentOrder toDTOResponse(PaymentOrderEntity source);

    PaymentOrderStatusResponse toStatusResponse(PaymentOrderStatusProjection source);
}
