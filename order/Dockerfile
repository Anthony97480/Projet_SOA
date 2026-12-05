FROM eclipse-temurin:21-jre

WORKDIR /order

COPY --from=build /target/*.jar order.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","order.jar"]
