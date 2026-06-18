FROM eclipse-temurin:25-jdk-alpine
WORKDIR /app
RUN apk add --no-cache dos2unix
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN dos2unix mvnw
RUN chmod +x mvnw
RUN ./mvnw dependency:go-offline
COPY src ./src
RUN ./mvnw clean package -DskipTests
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "target/ProyectoEleccionesUD-0.0.1-SNAPSHOT.jar"]