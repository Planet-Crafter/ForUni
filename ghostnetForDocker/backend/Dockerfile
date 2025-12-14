# Backend Dockerfile für GhostNet
FROM eclipse-temurin:17-jdk AS runtime
WORKDIR /app
COPY target/ghostnet-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
