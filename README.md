# Payment Order API
## Migración de Servicio SOAP a REST — Enfoque Contract-First (OpenAPI 3.0)

Este microservicio forma parte del programa de modernización tecnológica de la entidad bancaria, cuyo objetivo es migrar servicios legados **SOAP** hacia una arquitectura **REST**, escalable, interoperable y alineada a las mejores prácticas actuales.  
El presente servicio corresponde a la gestión de **órdenes de pago (Payment Orders)**.

---

## 1. Propósito del Proyecto

El servicio **Payment Order API** reemplaza un servicio SOAP heredado mediante la implementación de un API REST construida bajo la metodología **Contract-First**, garantizando:

- Estandarización de contratos mediante OpenAPI 3.0
- Claridad técnica y funcional desde el inicio
- Reducida dependencia del servicio SOAP original
- Mayor mantenibilidad y facilidad de integración con sistemas modernos

---

## 2. Metodología Aplicada

### ✔ Contract-First con OpenAPI 3.0
- Se generó un contrato inicial a partir del análisis del WSDL original.  
  
##### **Ubicación del borrador:** 
    openapi/openapi-draft.yaml

##### El contrato definitivo se encuentra en:
    src/main/resources/openapi/payment-order.yaml


##### Las clases generadas a partir del contrato se ubican en:
    target/generated-sources/openapi

##### Configuración de paquetes de salida:
    
`<apiPackage>com.serviciosrchamba.ec.api</apiPackage>
<modelPackage>com.serviciosrchamba.ec.api.model</modelPackage>`

### ✔ Generación del código

##### Para generar clases de contrato y DTOs:
    mvn clean generate-sources

##### Para generar implementaciones de MapStruct:
    mvn compile


## 3. Documentación de Trabajo Asistido por IA

La carpeta ai/ contiene el registro de todas las interacciones utilizadas durante el análisis y desarrollo, incluyendo:

```
/ai
├── prompts.md        # Prompts aplicados en cada etapa del desarrollo
├── decisions.md      # Validaciones técnicas y correcciones humanas
└── generations/      # Respuestas completas generadas por la IA
```

* **prompts.md →** contiene todos los prompts usados para análisis, diseño y generación.
* **decisions.md →** detalla qué respuestas fueron corregidas y por qué.
* **generations/ →** almacena todas las respuestas generadas, sin editar.


Esto permite trazabilidad total del trabajo asistido por IA.

## 4. Requerimientos Técnicos Software Necesario

* Java 17
* Maven 3.9+
* Docker y Docker Compose
* IntelliJ IDEA (recomendado)

## 5. Ejecución Local (Modo Desarrollo)

#### 5.1 Configuración inicial

Al clonar el proyecto:

1. Ingresar a src/main/resources/
2. Crear el archivo:
```
application.properties
```

copiando desde:
```
application.properties.dist
```

3. Configurar variables de conexión: reemplazar esos valores por su config.
```
spring.datasource.url=${SPRING_DATASOURCE_URL}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}
spring.jpa.hibernate.ddl-auto=${SPRING_JPA_HIBERNATE_DDL_AUTO}
```

#### 5.2 Ejecución

Generar clases y levantar el servicio:

```
mvn clean generate-sources
mvn compile
mvn spring-boot:run
```

### 6. Ejecución con Docker
Este proyecto incorpora la infraestructura necesaria para su ejecución en contenedores.

#### Archivos incluidos:

* Dockerfile
* docker-compose.yaml

####  Comando para levantar la solución completa

```
docker-compose up -d
```

El docker-compose despliega:

1. La API Payment Order
2. Una instancia de MySQL


####  Nota técnica:

El puerto expuesto hacia el host es 3307, mientras que dentro del contenedor el servicio corre en 3306.
Esto responde a un requerimiento de desarrollo donde el puerto 3306 ya se encontraba en uso.


### 7. Base de Datos

* Motor utilizado: MySQL
* Acceso mediante Spring Data JPA
* Estructura generada automáticamente según el contrato de dominio

##  8. Pruebas de Calidad y Validación

#### ✔ Pruebas Unitarias

* JUnit 5
* Mockito

#### ✔ Pruebas de Integración

* Testcontainers (MySQL)

#### ✔ Validación de Calidad de Código

Se incorporaron las herramientas:

* Checkstyle (estilo y convenciones)
* SpotBugs (análisis estático)

Las clases generadas por OpenAPI fueron excluidas mediante:
```
src/test/resources/spotbugs-exclusions.xml
```

Validación completa:

```
mvn verify
```

## 9. Tecnologías Utilizadas

```
Componente	    Versión / Tecnología

Lenguaje	        Java 17
Framework	        Spring Boot 3.3.7
API Contract	    OpenAPI 3.0
Serialización	    Jackson
Mapeo	            MapStruct
Persistencia	    JPA / Hibernate
Base de Datos	    MySQL
Contenedores	    Docker / Docker Compose
Testing	JUnit 5,    Mockito, Testcontainers
Calidad	            Checkstyle, SpotBugs
```

## 10. Estructura del Proyecto

```
project/
 ├── src/main/java
 │     └── lógica del dominio y controladores
 ├── src/main/resources
 │     ├── application.properties(.dist)
 │     └── openapi/payment-order.yaml
 ├── openapi/
 │     └── openapi-draft.yaml
 ├── ai/
 │     ├── prompts.md
 │     ├── decisions.md
 │     └── generations/
 ├── Dockerfile
 ├── docker-compose.yaml
 └── README.md

```


## 11. Consideraciones Finales

Este proyecto se entrega como una implementación completa y estandarizada que permite migrar un servicio legado SOAP hacia REST, manteniendo trazabilidad, calidad y prácticas modernas de ingeniería.

Se recomienda mantener actualizados los contratos OpenAPI y reforzar la integración continua con validaciones automáticas de calidad.