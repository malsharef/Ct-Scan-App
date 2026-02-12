
#--STAGE 1: Build--
FROM maven:3.9.4-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests


#--STAGE 2: Run--
FROM eclipse-temurin:17
WORKDIR /app
RUN apt-get update && apt-get install -y \
        libxext6 \
        libxrender1 \
        libxtst6 \
        libxi6 \
        libfreetype6 \
        && rm -rf /var/lib/apt/lists/*

COPY --from=build /app/ct-runtime/target/*-shaded.jar app.jar

CMD ["java", "-jar", "app.jar"]
