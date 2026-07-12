FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY governor-common ./governor-common
COPY governor-ingest ./governor-ingest
COPY sample-workload ./sample-workload
RUN mvn -pl sample-workload -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/sample-workload/target/sample-workload-*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
