package ru.al_training.base_1.b_SyntaxInJava;
    /*
    1. Примитивные и ссылочные типы
    Примитивы - Само значение напрямую в памяти (быстрые, не могут быть null).
    Ссылочные - Ссылку на объект в памяти (могут принимать значение null).
    • String — текст, локаторы, JSON-ответы (всегда в двойных кавычках).
    • Классы-обертки (Integer, Double, Boolean) — нужны для коллекций и работы с null (например, когда поле в API не пришло).
    • BigDecimal — золотой стандарт для денег в Java (избегает ошибок округления double).

    2. Приведение типов (Casting)
    Преобразование одного типа в другой:
    • Неявное (расширяющее): из меньшего в большее — Java делает сама без потери данных (int - long - double).
    • Явное (сужающее): из большего в меньшее — нужно указать тип в скобках, дробная часть при этом отбрасывается (не округляется!).

    3. Константы (final)
    Ключевое слово final запрещает изменять значение переменной после первого присвоения. Имена констант принято писать в UPPER_SNAKE_CASE. fаinal double MAX_DISCOUNT = 50.0;
     */

public class Part1_2_1_VariablesAndDataTypes {
    public static void main(String[] args) {

        int completedSteps = 7;
        int totalSteps = 10;
        double ratio = (double) completedSteps / totalSteps; // если не поставить double, то будет просто ноль
        System.out.println(ratio);
        System.out.println("_______________");

        char firstLetter = 'A';
        int letterCode = (int) firstLetter;
        System.out.println(letterCode);
        System.out.println("_______________");

        long userId = 100500L;
        int shortId = (int) userId;
        System.out.println(shortId);
        System.out.println(userId);

    }
}

