FROM maven:3.9.6-eclipse-temurin-21 AS builder
RUN  echo "5bda40601d244532ad67fc43c6d58718" >> /etc/machine-id
COPY target/*.jar application.jar
RUN java -Djarmode=layertools -jar application.jar extract

FROM eclipse-temurin:21.0.1_12-jre-alpine
COPY --from=builder dependencies/ ./
COPY --from=builder snapshot-dependencies/ ./
COPY --from=builder spring-boot-loader/ ./
COPY --from=builder application/ ./
COPY --from=builder /etc/machine-id /etc/
RUN apk add --no-cache curl
ENTRYPOINT ["java", "org.springframework.boot.loader.JarLauncher"]