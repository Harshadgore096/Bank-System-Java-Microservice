
#Strat wuit the base image containing the Java runtime
FROM amazoncorretto:17-alpine-jdk

LABEL maintainer="eazybank.com"

#Add the application's jar to Image
COPY target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar

#execute the application
ENTRYPOINT ["java","-jar","accounts-0.0.1-SNAPSHOT.jar"]

