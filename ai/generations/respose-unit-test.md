Perfecto, Ronny. Vamos a abordar unit tests. Te daré ejemplos de JUnit 5 + Mockito para las distintas capas que mencionaste (dominio, validaciones, mappers).

# 1️⃣ Unit Test – Dominio (PaymentOrderService / UseCase)

Ejemplo para probar la creación de una orden de pago:


class CreatePaymentOrderUseCaseTest {

    private PaymentOrderRepositoryPort repository;
    private CreatePaymentOrderUseCase useCase;

    @BeforeEach
    void setup() {
        repository = mock(PaymentOrderRepositoryPort.class);
        useCase = new CreatePaymentOrderUseCase(repository);
    }

    @Test
    void shouldCreatePaymentOrderSuccessfully() {
        PaymentOrderInitiationRequest request = new PaymentOrderInitiationRequest();
        request.setExternalReferenceId("EXT123");
        request.setDebtorAccount("DEB123");
        request.setCreditorAccount("CRED123");
        request.setAmount(100.0);
        request.setCurrency("USD");

        PaymentOrder savedOrder = new PaymentOrder("PO123", "EXT123", "DEB123", "CRED123", 100.0, "USD", PaymentOrderStatus.PENDING);
        when(repository.save(any(PaymentOrder.class))).thenReturn(savedOrder);

        PaymentOrderInitiationResponse response = useCase.create(request);

        assertThat(response).isNotNull();
        assertThat(response.getPaymentOrderId()).isEqualTo("PO123");
        assertThat(response.getStatus()).isEqualTo("PENDING");

        // verify repository interaction
        ArgumentCaptor<PaymentOrder> captor = ArgumentCaptor.forClass(PaymentOrder.class);
        verify(repository, times(1)).save(captor.capture());
        assertThat(captor.getValue().getExternalReferenceId()).isEqualTo("EXT123");
    }
}


# 2️⃣ Unit Test – Mapper (MapStruct)

class PaymentOrderMapperTest {

    private final PaymentOrderMapper mapper = PaymentOrderMapper.INSTANCE;

    @Test
    void shouldMapRequestToEntity() {
        PaymentOrderInitiationRequest request = new PaymentOrderInitiationRequest();
        request.setExternalReferenceId("EXT001");
        request.setAmount(50.0);

        PaymentOrderEntity entity = mapper.toEntity(request);

        assertThat(entity).isNotNull();
        assertThat(entity.getExternalReferenceId()).isEqualTo("EXT001");
        assertThat(entity.getAmount()).isEqualTo(50.0);
    }
}


Ejemplo: GetPaymentOrderUseCase lanza excepción

Supongamos que tu UseCase lanza una excepción personalizada PaymentOrderNotFoundException si no encuentra la orden:



public class GetPaymentOrderUseCase {

    private final PaymentOrderRepositoryPort repository;

    public GetPaymentOrderUseCase(PaymentOrderRepositoryPort repository) {
        this.repository = repository;
    }

    public PaymentOrder getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new PaymentOrderNotFoundException("Payment order not found: " + id));
    }
}
