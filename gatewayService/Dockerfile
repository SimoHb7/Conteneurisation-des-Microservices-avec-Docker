FROM eclipse-temurin:21-jre-alpine
VOLUME /tmp
COPY target/gateway-service-1.0.0.jar gateway-service.jar
ENTRYPOINT ["java","-jar","/gateway-service.jar"]
