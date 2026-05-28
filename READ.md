# OTP Service

Учебный backend-проект на Spring Boot для генерации, хранения и проверки OTP-кодов (One-Time Password).

## Функционал проекта

### Аутентификация

* Регистрация пользователей
* Авторизация пользователей
* JWT-аутентификация
* Хеширование паролей через BCrypt

### OTP-система

* Генерация OTP-кодов
* Проверка OTP-кодов
* Срок действия OTP
* Статусы OTP:

    * ACTIVE
    * USED
    * EXPIRED

### Администрирование

* Просмотр пользователей
* Просмотр OTP-кодов
* Изменение конфигурации OTP
* Удаление пользователей и их OTP-кодов

### Каналы уведомлений

* Сохранение OTP в файл
* Email-уведомления
* Telegram-уведомления (заглушка)

---

# Используемые технологии

* Java 17
* Spring Boot 3
* Spring Web
* Spring Data JPA
* PostgreSQL
* JWT
* BCrypt
* Maven

---

# Структура проекта

```text
controller/
model/
repository/
service/
```

---

# Настройка PostgreSQL

Создать базу данных:

```sql
CREATE DATABASE otp_service;
```

---

# application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/otp_service
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# Запуск проекта

## Через IntelliJ IDEA

Запустить класс:

```text
OtpServiceApplication
```

## Через Maven

```bash
mvn spring-boot:run
```

---

# API

## Регистрация пользователя

```http
POST /api/auth/register
```

Параметры:

```text
login
password
```

Пример:

```text
http://localhost:8080/api/auth/register?login=test5&password=12345
```

---

## Авторизация

```http
POST /api/auth/login
```

Пример:

```text
http://localhost:8080/api/auth/login?login=test5&password=12345
```

Возвращает JWT-token.

---

## Генерация OTP

```http
GET /api/otp/generate
```

Пример:

```text
http://localhost:8080/api/otp/generate?login=test5
```

---

## Проверка OTP

```http
GET /api/otp/validate
```

Пример:

```text
http://localhost:8080/api/otp/validate?login=test5&code=9831
```

---

# Admin API

## Получить конфигурацию OTP

```text
http://localhost:8080/api/admin/config
```

---

## Изменить конфигурацию OTP

```text
http://localhost:8080/api/admin/config/update?codeLength=4&validityMinutes=2
```

---

## Получить всех пользователей

```text
http://localhost:8080/api/admin/users
```

---

## Получить все OTP-коды

```text
http://localhost:8080/api/admin/otp
```

---

## Удалить пользователя

```text
http://localhost:8080/api/admin/user/delete?id=1
```

---

# Особенности проекта

Для упрощения тестирования OTP-endpoints реализованы через GET-запросы.

В production рекомендуется использовать POST-запросы для передачи OTP-кодов.

---

# Автор

Белякова Оксана Александровна.

Учебный проект по разработке OTP-сервиса на Spring Boot.
