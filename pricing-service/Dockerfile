# Use pre-built JAR from local build to avoid network issues in Docker
FROM eclipse-temurin:17-jre AS builder
WORKDIR /build
COPY pricing-service/target/*.jar app.jar

# ---- Runtime stage ----
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /build/app.jar app.jar
EXPOSE 8084 9091
ENTRYPOINT ["java", "-jar", "/app/app.jar"]