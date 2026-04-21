# Job Tracker API

REST API для обліку відгуків на вакансії та відстеження процесу пошуку роботи.Pet-проект для трейні позиції.

## Стек технологій

Java 21 | Spring Boot 3.5 | PostgreSQL | Flyway | Swagger/OpenAPI | Maven

## Архітектура

Контролер -> Сервіс -> Репозиторій. Розділення Entity та DTO для безпеки API.

## Запуск

### 1. Піднімаємо PostgreSQL

```bash
docker-compose up -d
```

### 2. Запускаємо застосунок

```bash
./mvnw spring-boot:run
```

Або в IDE (IntelliJ, VS Code з плагіном).

## API ендпоінти

| Метод | Шлях | Опис |
|-------|------|------|
| GET | /api/applications | Всі заявки (пагінація + фільтр по статусу) |
| GET | /api/applications/{id} | Одна заявка по ID |
| POST | /api/applications | Створити заявку |
| PUT | /api/applications/{id} | Оновити заявку |
| DELETE | /api/applications/{id} | Видалити заявку |

### Параметри запиту

- `status` — WISHLIST, APPLIED, INTERVIEW, OFFER, REJECTED
- `page` — номер сторінки (default: 0)
- `size` — розмір сторінки (default: 20)

## Swagger документація

Після запуску: http://localhost:8080/swagger-ui.html

## Запуск тестів

```bash
./mvnw test
```

Тести використовують H2 в пам'яті, не потребують PostgreSQL.

## Структура проекту

```
src/main/java/com/ystpnk/job_tracker/
├── controller/    # REST контролери
├── service/       # Бізнес-логіка
├── repository/    # Робота з БД через JPA
├── model/         # Entity та Enum
├── dto/           # Data Transfer Objects
└── exception/     # Обробка помилок