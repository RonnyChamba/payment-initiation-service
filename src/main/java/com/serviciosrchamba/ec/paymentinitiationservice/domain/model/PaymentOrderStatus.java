package com.serviciosrchamba.ec.paymentinitiationservice.domain.model;

public enum PaymentOrderStatus {
    PENDING,         // La orden fue creada pero aún no iniciada
    EXECUTED,        // El pago se completó exitosamente
    REJECTED,        // El banco rechazó la orden (validación, fondos, etc.)
    FAILED,          // Error durante el procesamiento (caída del sistema, timeout)
    CANCELLED       // Cancelada por el cliente o el sistema antes de ejecutarse
    }
