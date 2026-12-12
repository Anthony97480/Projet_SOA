FROM eclipse-temurin:21-jre

WORKDIR /inventory

COPY target/*.jar inventory.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","inventory.jar"]