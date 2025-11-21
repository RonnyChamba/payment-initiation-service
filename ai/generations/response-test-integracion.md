Aquí tienes 3 pruebas de integración completas usando Testcontainers + MySQL para tus casos de uso del módulo Payment Initiation, junto con los pasos y buenas prácticas para asegurar la calidad de los tests.

# ✅ Pruebas de Integración con Testcontainers (MySQL)

## 1️⃣ Prueba de integración — Crear Payment Order (POST /payment-orders)

Objetivo: comprobar el flujo completo desde el controlador hasta la BD real en Testcontainers.

Escenario

* Request válido.
* Validación de reglas de dominio.
* Persistencia real en MySQL Testcontainer.
* Respuesta 201 con datos generados.

### Código
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class CreatePaymentOrderIT {

    @Container
    static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.3")
            .withDatabaseName("payments")
            .withUsername("root")
            .withPassword("root");

    @DynamicPropertySource
    static void configureProps(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mysql::getJdbcUrl);
        registry.add("spring.datasource.username", mysql::getUsername);
        registry.add("spring.datasource.password", mysql::getPassword);
    }

    @Autowired
    TestRestTemplate rest;

    @Autowired
    PaymentOrderRepository repo;

    @Test
    void shouldCreatePaymentOrder() {
        var request = new PaymentOrderRequest(
                "12345", "USD", BigDecimal.valueOf(100.50), "Test payment"
        );

        var response = rest.postForEntity("/payment-orders", request, PaymentOrderResponse.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertTrue(repo.findAll().size() == 1);
    }
}


## 2️⃣ Prueba de integración — Obtener Payment Order (GET /payment-orders/{id})

Objetivo: validar el flujo de lectura desde la BD real.

Escenario

* Hay un registro persistido previamente.
* Debe retornar 200 y los datos correctos.

`@Test
void shouldGetPaymentOrderById() {
var entity = new PaymentOrder("12345", "USD", BigDecimal.valueOf(50), PaymentOrderStatus.PENDING);
var saved = repo.save(entity);

    var response = rest.getForEntity("/payment-orders/" + saved.getId(), PaymentOrderResponse.class);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(saved.getId(), response.getBody().id());
}`

## 3️⃣ Prueba de integración — Validación (400 Bad Request)

Objetivo: asegurar que la validación de entrada funciona igual que en producción.

Escenario

`* Monto inválido o campo requerido vacío.
* Debe retornar ProblemDetail con código 400.
  @Test
  void shouldReturnBadRequestWhenInvalidRequest() {
  var request = new PaymentOrderRequest(
  "", "USD", BigDecimal.ZERO, "Invalid payment"
  );

  var response = rest.postForEntity("/payment-orders", request, ProblemDetail.class);

  assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
  assertEquals("Invalid request data", response.getBody().getTitle());
  }`
