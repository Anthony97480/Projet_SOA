FROM eclipse-temurin:21-jre

WORKDIR /config

COPY target/*.jar config.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","config.jar"]