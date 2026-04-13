# Multi-stage build for JavaFX application
FROM maven:3.9-eclipse-temurin-19 AS builder

WORKDIR /app
COPY pom.xml .
COPY src ./src
COPY mvnw ./mvnw
COPY .mvn ./.mvn

# Ensure mvnw is executable
RUN chmod +x mvnw

# Build the application
RUN ./mvnw clean package -DskipTests

# Final image - runtime
FROM eclipse-temurin:19-jdk

# Install necessary libraries for JavaFX
RUN apt-get update && apt-get install -y \
    libgl1-mesa-glx \
    libxrender1 \
    libxrandr2 \
    libxtst6 \
    libxi6 \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

# Copy built application jar
COPY --from=builder /app/target/register-1.0-SNAPSHOT-shaded.jar /app/app.jar

# For GUI support (X11 forwarding)
# Default for macOS/Windows Docker
ENV DISPLAY=host.docker.internal:0

CMD ["java", "-jar", "app.jar"]
