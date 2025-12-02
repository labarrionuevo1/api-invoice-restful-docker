FROM openjdk:17.0.2
WORKDIR /app
COPY target/*.jar invoice-api.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "invoice-api.jar"]