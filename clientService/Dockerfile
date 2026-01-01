FROM eclipse-temurin:21-jre-alpine
VOLUME /tmp
COPY target/client-service-1.0.0.jar client-service.jar
ENTRYPOINT ["java","-jar","/client-service.jar"]
