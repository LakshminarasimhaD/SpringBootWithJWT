# Start with a base image containing Java 17
FROM openjdk:17-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the packaged JAR file into the container
# The "target" folder is created by the Maven build
COPY target/SpringBootWithJWTAuthentication-0.0.1-SNAPSHOT.jar app.jar

# Expose the port on which the Spring Boot application runs
EXPOSE 8080

# Define the command to run the application when the container starts
CMD ["java", "-jar", "app.jar"]
