FROM eclipse-temurin:21-jre-alpine
VOLUME /tmp
COPY target/voiture-service-1.0.0.jar voiture-service.jar
ENTRYPOINT ["java","-jar","/voiture-service.jar"]
