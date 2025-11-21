# ============================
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
