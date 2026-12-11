FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /workspace
COPY ../.. .
RUN ./mvnw -B -DskipTests package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /workspace/target/demo-*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
