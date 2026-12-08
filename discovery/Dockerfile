FROM eclipse-temurin:21-jre

WORKDIR /discovery

COPY target/*.jar discovery.jar

EXPOSE 8761

ENTRYPOINT ["java","-jar","discovery.jar"]