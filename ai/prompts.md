# Analisis WSDL

Te voy a dar un WSDL de un servicio SOAP que maneja órdenes de pago. Resume:
1) operaciones disponibles (names & descripción),
2) tipos complejos (nombres y campos),
3) posibles estados de una orden (según elementos del WSDL),
4) sugerencias de modelo REST (recursos y campos principales).
   Devuélvelo en lista y mapea cada tipo XML a un posible objeto Java (nombre y atributos).


# Con base en el resumen del WSDL (adjunto), propón un mapping hacia el estándar BIAN Payment Initiation / PaymentOrder.

Incluye: recursos REST (paths), modelos (campos), y estados (enum). Sugiere un OpenAPI.yml base con endpoints POST /payment-initiation/payment-orders, GET /payment-initiation/payment-orders/{id} y GET /.../status.
