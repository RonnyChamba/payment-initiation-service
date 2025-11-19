Perfecto, Ronny.

Vamos a configurar el plugin openapi-generator siguiendo tu arquitectura hexagonal y buenas prácticas para un enfoque contract-first real.


# ✅ 1. Ubicación recomendada para colocar el openapi.yaml

La mejor práctica es:

`src/main/resources/openapi/payment-initiation/payment-order.yaml`

¿Por qué esta ruta?

* ✔ Evita mezclar contratos con otros recursos
* ✔ Permite tener múltiples contratos REST en el futuro
* ✔ Es claro para revisores y estándares enterprise
* ✔ Compatible con openapi-generator sin configuración extra


# ✅ 2. Dependencia necesaria para usar openapi-generator Maven Plugin

En el pom.xml debes agregar:

<build>
  <plugins>

    <!-- OpenAPI Generator -->
    <plugin>
      <groupId>org.openapitools</groupId>
      <artifactId>openapi-generator-maven-plugin</artifactId>
      <version>7.4.0</version>
      <executions>
        <execution>
          <id>generate-api</id>
          <phase>generate-sources</phase>
          <goals>
            <goal>generate</goal>
          </goals>
          <configuration>
            <inputSpec>${project.basedir}/src/main/resources/openapi/payment-initiation/payment-order.yaml</inputSpec>
            <generatorName>spring</generatorName>

            <!-- Contract-first: genera únicamente interfaces -->
            <interfaceOnly>true</interfaceOnly>

            <!-- No generar controladores concretos -->
            <apiPackage>com.bank.payment.api</apiPackage>
            <modelPackage>com.bank.payment.api.model</modelPackage>

            <configOptions>
              <dateLibrary>java8</dateLibrary>
              <useTags>true</useTags>
              <useBeanValidation>true</useBeanValidation>
              <java8>true</java8>
              <skipDefaultInterface>true</skipDefaultInterface>
              <interfaceOnly>true</interfaceOnly>
            </configOptions>

            <output>${project.build.directory}/generated-sources/openapi</output>
          </configuration>
        </execution>
      </executions>
    </plugin>

  </plugins>
</build>


# ✅ 3. ¿Dónde quedará el código generado?

El plugin generará:

📂 target/generated-sources/openapi

Usualmente Maven reconoce esa carpeta automáticamente como fuente.
Si deseas asegurarte, agrega:

<plugin>
        <groupId>org.codehaus.mojo</groupId>
        <artifactId>build-helper-maven-plugin</artifactId>
        <version>3.4.0</version>
        <executions>
          <execution>
            <id>add-source</id>
            <phase>generate-sources</phase>
            <goals>
              <goal>add-source</goal>
            </goals>
            <configuration>
              <sources>
                <source>${project.build.directory}/generated-sources/openapi/src/main/java</source>
              </sources>
            </configuration>
          </execution>
        </executions>
</plugin>


# 4. Estructura recomendada del proyecto (hexagonal + openapi)

src/main/java/com/bank/payment/
├── application/
├── domain/
│     ├── model/
│     ├── service/
│     ├── repository/
├── infrastructure/
│     ├── adapter/in/
│     │         └── rest/
│     ├── adapter/out/
│     │         ├── persistence/
│     │         └── soap (si hubiera)
│     ├── config/
src/main/resources/
├── openapi/payment-initiation/payment-order.yaml


**Cuando openapi-generator se ejecute, tendrás:**

`target/generated-sources/openapi/
├── com/bank/payment/api/PaymentOrdersApi.java   ← (interfaces)
├── com/bank/payment/api/model/…
`


## Tu controlador real implementará esas interfaces:

`@RestController
@RequiredArgsConstructor
public class PaymentOrdersController implements PaymentOrdersApi {

    private final CreatePaymentOrderHandler handler;

    @Override
    public ResponseEntity<PaymentOrderCreatedResponse> createPaymentOrder(PaymentOrderRequest req) {
        return ResponseEntity.ok(handler.handle(req));
    }

}`

