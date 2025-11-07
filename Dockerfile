FROM maven:3.9-eclipse-temurin-17 AS build

# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the Spring Boot JAR file into the container
COPY target/async-api-0.0.1-SNAPSHOT.jar /app/async-api-0.0.1-SNAPSHOT.jar

# Step 4: Expose the port your application runs on
EXPOSE 8080

# Step 5: Define the command to run your Spring Boot application
CMD ["java", "-jar", "/app/async-api-0.0.1-SNAPSHOT.jar"]