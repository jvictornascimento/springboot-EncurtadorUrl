FROM maven:4.0.0-rc-5-amazoncorretto-21 AS build
LABEL authors="João Victor"

COPY src /app/src
COPY pom.xml /app

WORKDIR /app
RUN  mvn clean install

FROM amazoncorretto:21-alpine

COPY --from=build /app/target/encurtador-url-0.0.1.jar /app/app.jar

WORKDIR /app
CMD ["java", "-jar", "app.jar"]