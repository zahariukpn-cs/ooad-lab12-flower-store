# Stage 1: build and run the tests. `docker build .` fails if a test fails.
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B verify

# Stage 2: a small image that only runs the demo.
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/flower-store-1.0.0.jar app.jar
COPY images ./images
ENTRYPOINT ["java", "-jar", "app.jar"]
