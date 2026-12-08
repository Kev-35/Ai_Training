package ru.al_training.base_1.a_Base;

public class Part1_1_2_Maven {
    public static void main(String[] args) {
        /*
        Когда вы пишете реальные автотесты, вам постоянно нужны сторонние инструменты: JUnit (запуск тестов), RestAssured (API), Selenide (браузер), Allure (отчёты). Без сборщика пришлось бы вручную качать десятки .jar-архивов из интернета и следить за их версиями.
        Maven решает две задачи:
        1. Сам скачивает нужные библиотеки из центрального репозитория (Maven Central), если прописать их в специальном файле.
        2. Запускает сборку и тесты одинаково на любом компьютере (на вашем MacBook и на сервере в Jenkins).
         */

        /*
        В любом Maven-проекте строго фиксированное дерево папок:
        • src/main/java — основной код (в автоматизации сюда кладут утилиты, модели данных, Page Object-ы).
        • src/main/resources — настройки и файлы проекта (config.properties, схемы, картинки для загрузки).
        • src/test/java — сами тестовые классы.
        • src/test/resources — файлы, нужные только для тестов.
        • pom.xml (Project Object Model) — главный паспорт и конфигурация проекта в корневой папке.
         */

        /*
        pom.xml написан на языке тегов XML. В нём три главных блока:
1. Координаты вашего проекта (как он называется и какая у него версия):xml
        <groupId>ru.al_training</groupId>
        <artifactId>java-aqa-practice</artifactId>
        <version>1.0-SNAPSHOT</version>

2. <properties> — настройки сборки (версия Java и кодировка):xml
<properties>
    <maven.compiler.source>21</maven.compiler.source>
    <maven.compiler.target>21</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>

3. <dependencies> — список библиотек, которые вы подключаете. Каждая библиотека заворачивается в тег <dependency>:xml
<dependencies>
    <dependency>
        <groupId>net.datafaker</groupId>
        <artifactId>datafaker</artifactId>
        <version>2.4.2</version>
    </dependency>
</dependencies>
        */

        /*
        • mvn compile — компилирует код из src/main/java.
        • mvn test — компилирует код и запускает все тесты из src/test/java.

        На практике чаще всего используют связку
        mvn clean test — сначала очистить старое,
        затем прогнать тесты на свежем коде.
         */


    }
}