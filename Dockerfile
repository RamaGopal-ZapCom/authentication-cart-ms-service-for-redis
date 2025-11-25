# ===============================
# Dockerfile for authentication-service
# ===============================

# 1. Use a lightweight Java 17 runtime image
FROM eclipse-temurin:17-jdk-alpine

# 2. Set working directory inside the container
WORKDIR /app

# 3. Copy the JAR file built by Maven into the container
COPY target/authentication-service.jar /app/authentication-service.jar

# 4. Expose the port your Spring Boot app runs on
EXPOSE 8082

# 5. Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "authentication-service.jar"]
