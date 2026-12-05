FROM eclipse-temurin:21-jre

WORKDIR /inventory

COPY target/*.jar inventory.jar

EXPOSE 8081

ENTRYPOINT ["java","-jar","inventory.jar"]