FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY governor-common ./governor-common
COPY governor-ingest ./governor-ingest
COPY sample-workload ./sample-workload
RUN mvn -pl governor-ingest -am -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/governor-ingest/target/governor-ingest-*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
