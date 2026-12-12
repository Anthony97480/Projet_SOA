FROM eclipse-temurin:21-jre

WORKDIR /order

COPY target/*.jar order.jar

EXPOSE 8081

ENTRYPOINT ["java","-jar","order.jar"]