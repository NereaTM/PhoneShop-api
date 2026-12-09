# 1: Build - compilar con Maven
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests -B

# 2: Runtime - imagen ligera solo para ejecutar
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
COPY --from=build /app/boot/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=dev", "app.jar"]