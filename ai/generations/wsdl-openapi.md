# Mapeo hacia BIAN – Payment Initiation / PaymentOrder

BIAN define que:

Domain → Payment Initiation

BQ → Payment Order

**Recursos sugeridos según BIAN:**

/payment-initiation/payment-orders
/payment-initiation/payment-orders/{id}
/payment-initiation/payment-orders/{id}/status


## Mapeo campo a campo (SOAP → REST/Bian)

| SOAP                   | REST                | Notas                     |
| ---------------------- | ------------------- | ------------------------- |
| externalId             | externalReferenceId | Identificador del cliente |
| debtorIban             | debtorAccount       | nombre más REST/BIAN      |
| creditorIban           | creditorAccount     | idem                      |
| amount                 | amount              | igual                     |
| currency               | currency            | igual                     |
| remittanceInfo         | remittanceInfo      | igual                     |
| requestedExecutionDate | executionDate       | naming más REST           |
| paymentOrderId         | id                  | ID interno generado       |
| status                 | status              | mantener enum             |
| lastUpdate             | lastUpdatedAt       | formato ISO8601           |


## Diseño REST final (endpoints)

1️⃣ POST /payment-initiation/payment-orders

Request body:

`{
"externalReferenceId": "abc-123",
"debtorAccount": "EC01234567890123456789",
"creditorAccount": "EC98765432109876543210",
"amount": 250.75,
"currency": "USD",
"remittanceInfo": "Pago de factura",
"executionDate": "2025-03-10"
}`

**Response:**

`{
"paymentOrderId": "PO-1234",
"status": "PENDING"
}
`

2️⃣ GET /payment-initiation/payment-orders/{id}

Devuelve toda la información de la orden.

3️⃣ GET /payment-initiation/payment-orders/{id}/status

Devuelve:

`{
"paymentOrderId": "PO-1234",
"status": "EXECUTED",
"lastUpdatedAt": "2025-03-11T09:22:15Z"
}
`

## OpenAPI 3.0 – BORRADOR COMPLETO (listo para usar)

Guarda esto como:
📄 openapi/openapi.yaml

Puedes ver el archivo de especificación aquí:  
[Ver payment-api.yaml](../../openapi/openapi-draft.yaml)