# Stage 1: JDK 21 환경에서 Gradle JAR 빌드
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /workspace
COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./
RUN sed -i 's/\r$//' gradlew && chmod +x gradlew
COPY src src
RUN ./gradlew clean bootJar -x test --no-daemon

# Stage 2: 경량 JRE 21 실행 환경
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=builder /workspace/build/libs/*.jar /app/app.jar
ARG APP_VERSION=v1
ENV APP_VERSION=${APP_VERSION}
ENV APP_COLOR=blue
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]