########################################
# Stage 1: Build the project with Maven
########################################
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copy pom.xml first (for better caching)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code
COPY src ./src

# Build the project (skip tests if quieres)
RUN mvn clean package -DskipTests

########################################
# Stage 2: Run the Demo class
########################################
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy the generated jar from build stage
COPY --from=build /app/target/notification-lib-1.0.0-SNAPSHOT.jar app.jar

# Run the demo main class
ENTRYPOINT ["java", "-jar", "app.jar"]
