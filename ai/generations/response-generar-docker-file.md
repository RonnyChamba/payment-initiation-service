Aquí tienes un Dockerfile multistage optimizado para Spring Boot 3 + Java 17 y un docker-compose que incluye tu microservicio + MySQL.

Ambos son listos para producción y para uso local.

# ✅ Dockerfile (Multistage Build)

Guárdalo como: Dockerfile

`# ============================
# 1) STAGE: BUILD THE JAR
# ============================
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copiar pom.xml y descargar dependencias (cache)
COPY pom.xml .
RUN mvn -q -e -B dependency:go-offline

# Copiar el código fuente
COPY src ./src

# Compilar y empaquetar
RUN mvn clean package -DskipTests

# ============================
# 2) STAGE: RUNTIME IMAGE
# ============================
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Crear un usuario no root por seguridad
RUN addgroup -S spring && adduser -S spring -G spring

USER spring:spring

# Copiar el jar resultante
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
`

# ✅ docker-compose.yml (App + MySQL)

Guárdalo como: docker-compose.yml

`version: "3.9"

services:

mysql:
image: mysql:8.0
container_name: payment_mysql
restart: always
environment:
MYSQL_ROOT_PASSWORD: root
MYSQL_DATABASE: paymentdb
MYSQL_USER: payment
MYSQL_PASSWORD: payment123
ports:
- "3306:3306"
volumes:
- mysql_data:/var/lib/mysql

payment-initiation-service:
build:
context: .
dockerfile: Dockerfile
container_name: payment_service
depends_on:
- mysql
environment:
SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/paymentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
SPRING_DATASOURCE_USERNAME: payment
SPRING_DATASOURCE_PASSWORD: payment123
SPRING_JPA_HIBERNATE_DDL_AUTO: update
SPRING_JPA_SHOW_SQL: "false"
SPRING_DATASOURCE_DRIVER_CLASS_NAME: com.mysql.cj.jdbc.Driver
ports:
- "8080:8080"
restart: always

volumes:
mysql_data:`

# 🔎 Cómo levantar todo


docker compose up --build
