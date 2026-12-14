FROM eclipse-temurin:27-jre-ubi10-minimal

COPY ./target/seMethods-0.1.0.2-jar-with-dependencies.jar /app/

WORKDIR /app

ENTRYPOINT ["java", "-jar", "seMethods-0.1.0.2-jar-with-dependencies.jar"]