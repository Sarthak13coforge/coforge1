# Use OpenJDK 21 as the base image
FROM eclipse-temurin:21-jdk

#FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy the JAR file into the container
COPY target/HelloApp.war app.war

# Expose application port
EXPOSE 8080

# Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.war"]