# Prompt Usados


# Analisis WSDL

Te voy a dar un WSDL de un servicio SOAP que maneja órdenes de pago. Resume:
1) operaciones disponibles (names & descripción),
2) tipos complejos (nombres y campos),
3) posibles estados de una orden (según elementos del WSDL),
4) sugerencias de modelo REST (recursos y campos principales).
   Devuélvelo en lista y mapea cada tipo XML a un posible objeto Java (nombre y atributos).


# Con base en el resumen del WSDL (adjunto), propón un mapping hacia el estándar BIAN Payment Initiation / PaymentOrder.

Incluye: recursos REST (paths), modelos (campos), y estados (enum). Sugiere un OpenAPI.yml base con endpoints POST /payment-initiation/payment-orders, GET /payment-initiation/payment-orders/{id} y GET /.../status.


# Generar interfaces y clases Java a partir del .yaml

Ahora devuelveme la configuracion necesaria agregar sobre el archivo pom.xml para generar las clases e interfaces de Java
a partir del archivo payment-order.yaml.

Dame paso a paso que plugins y depedencias compatibles con java 17 se deben agregar, ademas dame consideraciones a tener en cuenta
para esta etapa.

# Ajustes en el archivo payment-order.yaml

Realiza un ajuste en el siguiente archivo payment-order.yaml para modificar algunas propiedades del schema PaymentOrderInitiationRequest.

Cambia el tipo de dato de las siguientes propiedades: debtorAccount,creditorAccount y instructedAmount por la
siguiente estructura:
- debtorAccount debe ser de tipos object y contener la propiedad iban de tipo String
- creditorAccount debe ser de tipos object y contener la propiedad iban de tipo String
- instructedAmount debe ser de tipo objet y contener las propiedades amount y  currency

Dame solo la seccion a modificar con los cambios respectivos.



# Generación de Unit Tests


Generar tests unitarios para Spring Boot 3: lógica de dominio, MapStruct y validación de @Valid
usa Java la sintaxis de Java 17 y Junit5 y Mockito, genera dos casos de pruebas para los casos
donde obtenemos informacion, para el segundo caso valida que lanze la exception NotFoundException.


# Generación de pruebas de integracion

Requiero que generes 3 pruebas de integración utilizando testContainer  para mysql, considera 
los casos de uso que hemos venido trabajando. Prueba varios escenarios, desde la capa entrada Rest hasta que se persiste 
la informacion. Prueba asserciones para los codigo https comunies. Dame pasos a considerar para los test con el objetivo de asegurar la calidad del codigo.


# Generar Dockerfile y docker-compose

Genera un archivo Dockerfile multistage y un archivo docker-compose donde en este ultimo incluyas el servicio depayment
y ademas requiere que levantes un servicio de mysql. Para el servicio de api payment declara las variables de entorno
para la configuracion del datasource de JPA. Para el servicio de mysql crea una base de datos vacia llamada paymentdb.


# Prompt: Generación de README corporativo para el microservicio Payment Order API

Quiero que generes un archivo README.md con un estilo corporativo y profesional para un microservicio desarrollado en Java 17 y Spring Boot 3.3.7, correspondiente a la migración de un servicio SOAP hacia un servicio REST.

El README debe incluir lo siguiente:

1. **Contexto del proyecto**
   - Explicar que este microservicio forma parte del proceso de migración que realiza una entidad bancaria.
   - Indicar que se migró desde un servicio SOAP a REST utilizando la metodología Contract-First.

2. **Metodología aplicada**
   - Contract-First usando OpenAPI 3.0.
   - Indicar la ubicación del archivo `openapi/openapi-draft.yaml`.
   - Indicar la ubicación del contrato final: `src/main/resources/openapi/payment-order.yaml`.
   - Especificar la configuración usada para generar los contratos:
        ```
        <apiPackage>com.serviciosrchamba.ec.api</apiPackage>
        <modelPackage>com.serviciosrchamba.ec.api.model</modelPackage>
        <output>${project.build.directory}/generated-sources/openapi</output>
        ```
   - Indicar los comandos necesarios:
      - `mvn clean generate-sources`
      - `mvn compile` (para MapStruct)

3. **Documentación generada con IA**
   - Explicar que existe una carpeta `ai/` con:
      - `prompts.md`
      - `decisions.md`
      - `generations/` (respuestas completas)
   - Explicar que esto permite mantener trazabilidad del trabajo asistido con IA.

4. **Configuración local**
   - Indicar que el usuario debe copiar `application.properties.dist` a `application.properties`.
   - Indicar que debe configurar:
        ```
        spring.datasource.url=${SPRING_DATASOURCE_URL}
        spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
        spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}
        spring.jpa.hibernate.ddl-auto=${SPRING_JPA_HIBERNATE_DDL_AUTO}
        ```

5. **Ejecución local**
   - Explicar cómo levantarlo con Maven.

6. **Ejecución con Docker**
   - Indicar que se proveen:
      - Dockerfile
      - docker-compose.yaml
   - Indicar que el comando principal es:
        ```
        docker-compose up -d
        ```
   - Especificar que el servicio levanta:
      - API Payment Order
      - MySQL
   - Explicar que el puerto del host es 3307 aunque internamente es 3306.

7. **Tecnologías utilizadas**
   - Java 17, Spring Boot 3.3.7, JPA, MapStruct, OpenAPI 3.0,
     Docker, Docker Compose, JUnit 5, Mockito, Testcontainers,
     Checkstyle, SpotBugs.

8. **Pruebas**
   - Unitarias: JUnit + Mockito.
   - Integración: Testcontainers.
   - Calidad: Checkstyle + SpotBugs.
   - Indicar exclusiones de SpotBugs para clases generadas.

9. **Estructura del proyecto**
   - Incluir un árbol resumido mostrando:
      - src/main/java
      - src/main/resources
      - openapi/
      - ai/
      - Dockerfile
      - docker-compose.yaml

10. **Tono del README**
   - Formal, corporativo, profesional.
   - Dirigido a unidades técnicas de una entidad bancaria.
   - Con secciones bien estructuradas y lenguaje claro.

Genera el README con todos estos puntos, en Markdown, y listo para copiar.
