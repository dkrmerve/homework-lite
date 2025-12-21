FROM gradle:6.8.3-jdk11-hotspot AS build
WORKDIR /app
COPY . .
RUN gradle clean test bootJar --no-daemon

FROM eclipse-temurin:11-jre-jammy
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
