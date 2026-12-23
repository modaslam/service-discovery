FROM maven:3-eclipse-temurin-25 AS build
WORKDIR /app
COPY . .
RUN mvn -q package -DskipTests

# compose.yaml picks which of the three services an image runs
FROM eclipse-temurin:25-jre
ARG MODULE
COPY --from=build /app/${MODULE}/target/*.jar /app.jar
USER 1000
ENTRYPOINT ["java", "-jar", "/app.jar"]
