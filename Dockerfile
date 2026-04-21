FROM eclipse-temurin:21-jdk-alpine AS builder

WORKDIR /app

# Копіюємо тільки pom.xml і залежносі
COPY pom.xml .
COPY mvnw .
RUN chmod +x mvnw

# Завантажуємо залежності (кешуємо для швидкого rebuild)
RUN ./mvnw dependency:go-offline -B

# Копіюємо код і компілюємо
COPY src ./src
COPY pom.xml .
RUN ./mvnw package -DskipTests -B

# Фінальний образ - только runtime, без JDK
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Копіюємо готовий jar
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]