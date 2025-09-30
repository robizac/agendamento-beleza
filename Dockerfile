# -------------------------------------------------------------------------
# FASE 1: BUILD (Compilação do código)
# Usa uma imagem base que inclui o JDK (Java Development Kit) para compilar.
# -------------------------------------------------------------------------
FROM eclipse-temurin:21-jdk-alpine AS build

# Define o diretório de trabalho dentro do container
WORKDIR /app

# Copia os arquivos de configuração do Maven e as fontes
# O arquivo pom.xml precisa estar no diretório raiz para o build funcionar corretamente
COPY pom.xml .
COPY src ./src

# Empacota a aplicação Spring Boot em um arquivo JAR executável.
# O uso de -Dmaven.test.skip=true acelera a construção do Docker.
# Nota: pressupõe que o 'mvnw' ou 'mvn' esteja disponível na imagem base, o que é o caso com imagens JDK.
RUN ./mvnw package -Dmaven.test.skip=true

# -------------------------------------------------------------------------
# FASE 2: RUN (Execução da aplicação)
# Usa uma imagem base JRE (Java Runtime Environment) menor e mais segura.
# -------------------------------------------------------------------------
FROM eclipse-temurin:21-jre-alpine

# Define o diretório de trabalho
WORKDIR /app

# Copia o JAR empacotado da FASE 1 (build) para a FASE 2 (runtime)
# O nome do JAR é dinâmico, por isso usamos o curinga (*.jar) e renomeamos para app.jar
COPY --from=build /app/target/*.jar app.jar

# Expõe a porta padrão do Spring Boot
EXPOSE 8080

# Comando para executar a aplicação quando o container iniciar
ENTRYPOINT ["java", "-jar", "app.jar"]
