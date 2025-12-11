# Etapa 1: Construcción del JAR
FROM eclipse-temurin:17-jdk-alpine AS build

WORKDIR /app

COPY . .

RUN ./mvnw clean package -DskipTests

# Etapa 2: Imagen final para ejecutar el servicio
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copia el JAR generado desde la construcción
COPY --from=build /app/target/*.jar app.jar

# Render asigna el puerto en la variable PORT
ENV PORT=8080
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
