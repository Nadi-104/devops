
FROM eclipse-temurin:27-jre-ubi10-minimal

COPY ./target/classes/com /tmp/com

WORKDIR /tmp

ENTRYPOINT ["java", "com.napier.sem.App"]
