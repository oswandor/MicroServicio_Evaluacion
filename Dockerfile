# Simple Dockerfile for Spring Boot app
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app
# Copy the fat jar built by Maven (pipeline will run mvn package first)
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]

