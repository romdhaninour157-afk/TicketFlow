# Contexte de build = racine du dépôt (le pom lit ../contracts/proto et ../contracts/xsd)
# Use pre-built JAR from local build to avoid network issues in Docker
FROM eclipse-temurin:17-jre-alpine AS builder
WORKDIR /build
COPY booking-service/target/*.jar app.jar

# ---- Runtime stage ----
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN addgroup -S app && adduser -S app -G app
COPY --from=builder /build/app.jar app.jar
USER app
EXPOSE 8082
HEALTHCHECK --interval=15s --timeout=3s --retries=10 \
  CMD wget -qO- http://localhost:8082/actuator/health | grep -q UP || exit 1
ENTRYPOINT ["java","-jar","app.jar"]
