# Build Stage
FROM eclipse-temurin:17-jdk-alpine AS builder

WORKDIR /app
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

# Grant execution rights to the maven wrapper
RUN chmod +x ./mvnw || true

# Download dependencies (cache step)
RUN ./mvnw dependency:go-offline || true

COPY src ./src
# Build the application skipping tests
RUN ./mvnw clean package -DskipTests

# Runtime Stage (Lightweight JRE)
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar

# Expose port (8080 default)
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
