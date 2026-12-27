# YouTrack API Tests

Автотесты REST API YouTrack.

Java 17, Maven, REST Assured, JUnit 5, Jackson, Allure.

5 позитивных и 5 негативных тестов. Данные из CSV, 30 запусков в 2 потока. Автоматическое удаление тестовых данных.

## Клиенты

- IssueClient — работа с задачами.
- CommentClient — работа с комментариями.
- UserClient — получение текущего пользователя.

## Steps

- IssueSteps — действия с задачами.
- CommentSteps — действия с комментариями.
- UserSteps — проверка авторизации.

## Endpoints

- Endpoints — хранение путей API.

## Тесты

- BaseTest — настройка тестов и очистка данных.
- CreateIssueTest — создание задачи.
- GetIssueTest — получение задачи.
- UpdateIssueTest — изменение задачи.
- CommentTest — добавление комментария.
- DeleteIssueTest — удаление задачи.
- CreateIssueWithoutSummaryTest — создание без заголовка.
- CreateIssueWithoutProjectTest — создание без проекта.
- GetNonexistentIssueTest — получение несуществующей задачи.
- InvalidTokenTest — невалидный токен.
- EmptyCommentTest — пустой комментарий.