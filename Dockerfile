# ── BUILD STAGE ──
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
WORKDIR /app

# Copy dependency definition
COPY pom.xml .

# Download dependencies offline (cache layer)
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Package application (skip tests for faster deployment builds)
RUN mvn clean package -DskipTests

# ── RUNTIME STAGE ──
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copy packaged jar from build stage
COPY --from=build /app/target/sglenterprise-backend-1.0.0.jar app.jar

# Expose server port
EXPOSE 8080

# Configure production environment profiles
ENV SPRING_PROFILES_ACTIVE=prod

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]
