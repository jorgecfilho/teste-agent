FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copia arquivos de configuração do Maven
COPY pom.xml .

# Faz o download das dependências (cache eficiente)
RUN mvn -q -e -B dependency:go-offline

# Copia o código-fonte
COPY src ./src

# Build do jar
RUN mvn -q -e -B clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine AS runtime
WORKDIR /app

# Copia o jar gerado do estágio de build
COPY --from=build /app/target/demo-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]


