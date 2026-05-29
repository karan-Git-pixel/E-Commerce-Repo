# Use OpenJDK 21 as the base image
FROM openjdk:21-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the application JAR file (Make sure to build the JAR first)
COPY target/*.jar app.jar

# Copy the SSL certificate (root.crt) into the container
COPY root.crt root.crt


EXPOSE 8000

# Run the Java application
CMD ["java", "-jar", "app.jar"]
