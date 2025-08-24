# Используем официальный образ OpenJDK
FROM openjdk:17-jdk-slim

# Создаем рабочую директорию
WORKDIR /app

# Копируем собранный JAR файл в контейнер
COPY target/rest-api-withDB-*.jar app.jar
#COPY target/rest-api-withDB-0.0.1-SNAPSHOT.jar app.jar

# Открываем порт, на котором работает приложение
EXPOSE 8080

# Команда для запуска приложения
ENTRYPOINT ["java", "-jar", "app.jar"]
