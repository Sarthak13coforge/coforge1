# Use OpenJDK 21 as the base image
FROM eclipse-temurin:17-jdk AS build

#FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy the JAR file into the container
COPY . .

RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests



# Use OpenJDK 21 as the base image
FROM eclipse-temurin:17-jre

#FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy the JAR file into the container
COPY --from=build /app/target/*.war app.war

# Expose application port
EXPOSE 8080


# Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.war"]
