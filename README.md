# Лабораторные работы по Spring Boot

- **lab1** — простой REST-сервис: эндпоинты `/hello`, `/update-array`, `/show-array`, `/update-map`, `/show-map`, `/show-all-lenght` (порт 8080)
- **lab2** — REST-сервис с валидацией: `POST /feedback`, модели request/response, кастомные исключения и коды ошибок (порт 8082)
- **lab3** — доработка REST-сервиса: `DateTimeUtil`, перечисления `Codes`/`ErrorCodes`/`ErrorMessages`/`Systems`, сервисы `ModifyResponseService` (две реализации с `@Qualifier`), логирование slf4j `@Slf4j` (порт 8083)
- **lab4** — Сервис 2: копия Сервиса 1, принимает пересланный request, логирует время от получения request Сервисом 1 (порт 8084). Запускать вместе с lab3 (Сервис 1 в ЛР4 доработан: `ModifyRequestService` — изменение `source`/`systemTime` и пересылка в Сервис 2)
- **lab5** — расчёт годовой и квартальной премии: перечисление `Positions` (с `isManager`), `AnnualBonusService` с учётом високосного года, unit-тесты JUnit 5 (порт 8083, `mvn test`)
- **lab6** — REST CRUD + БД H2: слои entity/dao (EntityManager)/service/controller, `api/students` и `api/disciplines` с ответами об успехе/неуспехе (порт 8085, БД `testdb/students`, `ddl-auto=update`)
- **lab7** — веб-приложение Thymeleaf + Spring Data JPA + H2 + Actuator: формы студентов и учебных групп `/list`, `/groups` (порт 8086, actuator: `management.endpoints.web.exposure.include=*`)
- **lab8** — Spring Security: регистрация/логин, сущности User/Role (`@ManyToMany`), `CustomUserDetailsService`, BCrypt, страницы index/login/register/users (порт 8087)

Каждая папка — отдельный Maven-проект. Запуск:

```
cd lab1
mvn spring-boot:run
```

БД H2 (lab6–lab8) создаётся автоматически при первом старте в `<папка проекта>/testdb` и доступна для просмотра в DBeaver (H2 Embedded, путь до `testdb/students`).
