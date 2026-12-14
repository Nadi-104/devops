
FROM eclipse-temurin:27-jre-ubi10-minimal

COPY ./target/seMethods-1.0-SNAPSHOT-jar-with-dependencies.jar /app/

WORKDIR /app

ENTRYPOINT ["java", "-jar", "seMethods-1.0-SNAPSHOT-jar-with-dependencies.jar"]
