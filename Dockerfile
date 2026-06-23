FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /app

COPY . .

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre

COPY --from=builder \
    /app/money-transfer-aiva-presentation/money-transfer-aiva-presentation-web/money-transfer-aiva-presentation-web-context/target/money-transfer-aiva-presentation-web-context-1.0-SNAPSHOT.jar \
    app.jar

ENTRYPOINT ["java","-jar","/app.jar"]