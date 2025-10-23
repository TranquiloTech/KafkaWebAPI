# Usa imagem base do OpenJDK
FROM openjdk:17-jdk-slim

# Define diretório de trabalho dentro do container
WORKDIR /app

# Copia o JAR do projeto (supondo que ele é criado no target/)
COPY target/sb-kafka-consumer-0.0.1-SNAPSHOT.jar app.jar

# Expõe a porta (mesma usada no application.properties)
EXPOSE 8080

# Comando para iniciar o app
ENTRYPOINT ["java", "-jar", "app.jar"]
