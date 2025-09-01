# Simple Dockerfile for Spring Boot app
FROM eclipse-temurin:21-jre
COPY target/ParcijaniIspit3-1.0-SNAPSHOT.jar program.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "program.jar"]
