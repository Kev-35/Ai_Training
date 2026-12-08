package ru.al_training.base_1.a_Base;

public class Part1_1_1_getProppertys {
    public static void main(String[] args) {
        /*
         * 1. JVM (Java Virtual Machine) — виртуальная машина Java. Именно она исполняет ваш скомпилированный код (байт-код) и переводит его в команды, понятные процессору вашего MacBook (Apple Silicon M1/M2/M3 или Intel). Благодаря JVM код, написанный на macOS, без изменений запустится на Linux-сервере в CI/CD.
         * 2. JRE (Java Runtime Environment) — среда выполнения. Включает в себя JVM + стандартные библиотеки Java (работа со строками, списками, сетью и т.д.). JRE нужна простому пользователю, чтобы запускать готовые Java-программы, но писать код с ней нельзя.
         * 3. JDK (Java Development Kit) — комплект разработчика (и автоматизатора). Включает в себя JRE + инструменты разработки: компилятор (javac), отладчик, архиватор и т.д. Нам для работы нужен именно JDK.
         *
         * В автоматизации метод System.getProperty("ключ") используется постоянно — например, чтобы узнать, на какой ОС запущены тесты (локально на Mac или на Linux в Docker), и подставить нужный путь к файлам или драйверу.
         */

        String javaVersion = System.getProperty("java.version");
        String osName = System.getProperty("os.name");
        String osArch = System.getProperty("os.arch");
        String userName = System.getProperty("user.name");
        String userDir = System.getProperty("user.dir");
        System.out.println("___________________________");

        // Вариант 1.
        System.out.println("Версия Java - " + javaVersion + "\nОперационная система - " + osName + "\nАрхитектура - " + osArch +
                "\nИмя пользователя - " + userName + "\nДириктория пользователя - " + userDir);
        System.out.println("___________________________");

        //Вариант 2. (Если задать ширину левого столбца (например, %-25s — 25 символов с выравниванием по левому краю),
        // двоеточия и значения встанут строго друг под другом:
        System.out.printf("%-25s : %s%n", "Версия Java", javaVersion);
        System.out.printf("%-25s : %s%n", "Операционная система", osName);
        System.out.printf("%-25s : %s%n", "Архитектура", osArch);
        System.out.printf("%-25s : %s%n", "Имя пользователя", userName);
        System.out.printf("%-25s : %s%n", "Директория пользователя", userDir);
        System.out.println("___________________________");

        //Вариант 3. (через """ .... """)
        String report = """
                Версия Java             : %s
                Операционная система    : %s
                Архитектура             : %s
                Имя пользователя        : %s
                Директория пользователя : %s
                """.formatted(javaVersion, osName, osArch, userName, userDir);
        System.out.print(report);
        System.out.println("___________________________");

        //Вариант 4 (оптимальный printf = принт формат такой то)
        System.out.printf("Версия Java: %s%n", javaVersion);
        System.out.printf("Операционная система: %s%n", osName);
        System.out.printf("Архитектура: %s%n", osArch);
        System.out.printf("Имя пользователя: %s%n", userName);
        System.out.printf("Директория пользователя: %s%n", userDir);
        System.out.println("___________________________");

        /*
        Ключ	Что возвращает (пример на MacBook)
        "user.dir"	Путь к папке проекта (/Users/alex/IdeaProjects/aqa)
        "user.home"	Домашняя папка пользователя (/Users/alex)
        "java.io.tmpdir"	Папка для временных файлов (туда удобно сохранять скачанные в тестах файлы)
        "os.name"	Операционная система (Mac OS X, Linux, Windows 11)
        "java.version"	Версия установленной JDK (21.0.2)
        "file.encoding"	Кодировка по умолчанию (UTF-8)
         */
    }
}