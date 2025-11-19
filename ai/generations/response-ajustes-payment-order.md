Aquí tienes solo el ajuste solicitado aplicado dentro del schema
PaymentOrderInitiationRequest, manteniendo la estructura del resto del YAML sin cambios.

PaymentOrderInitiationRequest:
type: object
required:
- externalReference
  - debtorAccount
  - creditorAccount
  - instructedAmount
  - executionDate
  properties:
  externalReference:
  type: string

      debtorAccount:
        type: object
        required: [iban]
        properties:
          iban:
            type: string

      creditorAccount:
        type: object
        required: [iban]
        properties:
          iban:
            type: string

      instructedAmount:
        type: object
        required: [amount, currency]
        properties:
          amount:
            type: number
            format: double
          currency:
            type: string

      remittanceInfo:
        type: string

      executionDate:
        type: string
        format: date
