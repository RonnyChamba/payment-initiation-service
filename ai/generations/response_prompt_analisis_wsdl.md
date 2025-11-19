Aquí tienes un resumen completo, claro y estructurado del WSDL que enviaste, con:

* Operaciones disponibles,
* 
* Tipos complejos,
* 
* Estados posibles,
* 
* Propuesta de modelo REST,
* 
* Mapeo XML → Java POJO.


# ✅ 1. Operaciones disponibles (nombre + descripción inferred)

1. SubmitPaymentOrder

* Descripción: Registra/crea una nueva orden de pago.
* 
* Request: SubmitPaymentOrderRequest
* 
* Response: SubmitPaymentOrderResponse

2. GetPaymentOrderStatus

Descripción: Consulta el estado actual de una orden de pago previamente creada.

Request: GetPaymentOrderStatusRequest

Response: GetPaymentOrderStatusResponse

# ✅ 2. Tipos complejos (nombres y campos)

SubmitPaymentOrderRequest**

Campos:

* externalId: string
* 
* debtorIban: string
* 
* creditorIban: string
* 
* amount: decimal
* 
* currency: string
* 
* remittanceInfo: string (opcional)
* 
* requestedExecutionDate: date


**SubmitPaymentOrderResponse**

Campos:

* paymentOrderId: string
* 
* status: string


**GetPaymentOrderStatusRequest**

Campos:

* paymentOrderId: string

GetPaymentOrderStatusResponse

Campos:

* paymentOrderId: string
* 
* status: string
* 
* lastUpdate: dateTime


# ✅ 4. Sugerencias de modelo REST (recursos y campos)

Recursos REST sugeridos

POST /payment-orders

Crea/solicita una orden de pago.
Body recomendado (JSON → API moderna):

`{
"externalId": "string",
"debtorIban": "string",
"creditorIban": "string",
"amount": 100.50,
"currency": "EUR",
"remittanceInfo": "Pago factura 123",
"requestedExecutionDate": "2025-01-18"
}`

Respuesta:

`{
"paymentOrderId": "UUID",
"status": "RECEIVED"
}`


**GET /payment-orders/{id}/status**

Respuesta:

`{
"paymentOrderId": "UUID",
"status": "EXECUTED",
"lastUpdate": "2025-01-18T12:33:55Z"
}`


## **Modelo REST recomendado**

* Resource principal: /payment-orders
* 
* Subrecurso de estado: /payment-orders/{id}/status
* 
* Estados normalizados: Enum
* 
* Respuesta estructurada con fechas ISO-8601


# ✅ 5. Mapeo XML → Java (POJOs sugeridos)

SubmitPaymentOrderRequest → Java


`public class SubmitPaymentOrderRequest 
{
private String externalId;
private String debtorIban;
private String creditorIban;
private BigDecimal amount;
private String currency;
private String remittanceInfo; // optional
private LocalDate requestedExecutionDate;
}
`

SubmitPaymentOrderResponse → Java

`public class SubmitPaymentOrderResponse 
{
private String paymentOrderId;
private String status;
}`

GetPaymentOrderStatusRequest → Java
`public class GetPaymentOrderStatusRequest 
{
private String paymentOrderId;
}`

GetPaymentOrderStatusResponse → Java

`public class GetPaymentOrderStatusResponse 
{
private String paymentOrderId;
private String status;
private LocalDateTime lastUpdate;
}`

(Opcional) Enum de estados en Java

`public enum PaymentOrderStatus 
{
RECEIVED,
PENDING,
EXECUTED,
REJECTED,
FAILED,
CANCELLED
}`

# ¿Quieres que genere también?

✔ Un diagrama UML para estos tipos
✔ Un DTO REST final
✔ La estructura completa de un microservicio Spring Boot
✔ El contrato OpenAPI 3.0 equivalente

Solo dime y lo genero.