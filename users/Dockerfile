# Imagen base con Java 21
FROM eclipse-temurin:21-jre-alpine

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiar el JAR generado por Maven
COPY target/users-0.0.1-SNAPSHOT.jar app.jar

# Copiar las credenciales de Firebase
COPY src/main/resources/firebase-credentials.json firebase-credentials.json

# Variable de entorno para que Firebase encuentre las credenciales
ENV GOOGLE_APPLICATION_CREDENTIALS=/app/firebase-credentials.json

# Puerto que expone el contenedor
EXPOSE 8082

# Comando para ejecutar el microservicio
ENTRYPOINT ["java", "-jar", "app.jar"]