FROM amazoncorretto:17-alpine-jdk
COPY target/realtime-chat-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]