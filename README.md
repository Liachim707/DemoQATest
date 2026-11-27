# DemoQA — UI-тесты на Selenide

## Описание проекта

Проект содержит автоматизированные UI-тесты для учебного сайта [DemoQA](https://demoqa.com/). Тесты написаны на Java с использованием Maven, Selenide и JUnit 5.

Проверяются два пользовательских действия:

1. **Двойной клик по кнопке** — на странице [Buttons](https://demoqa.com/buttons) тест выполняет двойной клик по кнопке и проверяет, что появилось сообщение `You have done a double click`.
2. **Наведение курсора на кнопку** — на странице [Tool Tips](https://demoqa.com/tool-tips) тест наводит курсор на кнопку и проверяет появление подсказки `You hovered over the Button`.

Для выполнения действий используются методы Selenium `Actions`, а для поиска элементов и проверки результатов — Selenide.

## Используемые технологии

- Java 17
- Maven
- Selenide 7.9.4
- JUnit 5.13.4
- Maven Surefire Plugin 3.5.3

## Требования для запуска

Перед запуском убедитесь, что установлены:

- JDK 17 или новее;
- Apache Maven;
- браузер Google Chrome.

Проверьте установку Java и Maven командами:

```bash
java -version
mvn -version
```

## Как запустить проект

1. Клонируйте репозиторий:

   ```bash
   git clone https://github.com/Liachim707/DemoQATest.git
   ```

2. Перейдите в папку проекта:

   ```bash
   cd DemoQATest
   ```

3. Запустите тесты:

   ```bash
   mvn clean test
   ```

Maven автоматически загрузит необходимые зависимости и выполнит тесты в браузере Chrome.

## Где посмотреть результаты

После выполнения команды Maven создаст отчёты Surefire в каталоге:

```
target/surefire-reports/
```

В отчётах можно посмотреть результаты каждого теста и подробности ошибок, если они возникнут.

## Структура проекта

```
DemoQATest/
├── pom.xml
├── README.md
└── src/
    └── test/
        └── java/
            └── DemoQaTest.java
```
