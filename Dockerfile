FROM maven:3.9.14-amazoncorretto-21-alpine AS builder
WORKDIR ./backend
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests


FROM amazoncorretto:21-alpine
WORKDIR ./backend
COPY --from=builder /backend/target/MusicPlayer.jar MusicPlayer.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "./MusicPlayer.jar"]