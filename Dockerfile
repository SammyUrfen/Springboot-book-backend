FROM eclipse-temurin:21-jdk-alpine
LABEL maintainer="sammy.com"
COPY target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
