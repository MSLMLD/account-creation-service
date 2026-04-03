FROM openjdk:21-jdk-slim

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8082 9094

ENTRYPOINT ["java", "-jar", "app.jar"]
