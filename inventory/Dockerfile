# Multi-stage build para otimizar o tamanho da imagem
FROM maven:3.9.4-eclipse-temurin-17 AS build

WORKDIR /app

# Copiar arquivos de configuração do Maven primeiro (para cache)
COPY pom.xml .
COPY mvnw .
COPY mvnw.cmd .
COPY .mvn .mvn

# Baixar dependências (esta camada será cached)
RUN mvn dependency:go-offline -B

# Copiar código fonte
COPY src ./src

# Construir a aplicação
RUN mvn clean package -DskipTests

# Estágio de runtime - imagem menor
FROM eclipse-temurin:17-jre-alpine

# Instalar curl para health checks
RUN apk add --no-cache curl

# Criar usuário não-root para segurança
RUN addgroup -g 1001 -S spring && \
    adduser -u 1001 -S spring -G spring

WORKDIR /app

# Copiar apenas o JAR do estágio de build
COPY --from=build /app/target/inventory-*.jar app.jar

# Mudar ownership para usuário spring
RUN chown spring:spring app.jar

# Mudar para usuário não-root
USER spring

# Expor porta
EXPOSE 8080

# Configurar JVM para containers
ENV JAVA_OPTS="-Xmx512m -Xms256m -XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"

# Health check da aplicação
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
  CMD curl -f http://localhost:8080/actuator/health || exit 1

# Comando de inicialização
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -Dspring.profiles.active=dev -jar app.jar"]
