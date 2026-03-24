# Use Maven with OpenJDK 17 as base image
FROM maven:3.9.4-eclipse-temurin-17

# Set working directory
WORKDIR /app

# Copy project files
COPY pom.xml .
COPY src ./src

# Run tests (headless mode assumed in BaseTest)
CMD ["mvn", "clean", "test"]