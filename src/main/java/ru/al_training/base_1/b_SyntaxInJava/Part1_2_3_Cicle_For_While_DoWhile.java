package ru.al_training.base_1.b_SyntaxInJava;

import net.datafaker.Faker;

import java.util.Locale;

public class Part1_2_3_Cicle_For_While_DoWhile {
    public static void main(String[] args) {
        Faker faker = new Faker(Locale.of("en"));

    /*
    1. Классический цикл for (когда знаем точное количество повторений)
    Состоит из трех частей: старт; условие работы; шаг.
    Напечатает числа от 1 до 5:
    for (int i = 1; i <= 5; i++) {
    System.out.println("Итерация номер: " + i);
    }
    */
        for (int i = 0; i < 10; i++) {
            String email = faker.internet().emailAddress();
            System.out.println(email + "");
        }
        System.out.println("\n");
    /*
    2. Цикл while (когда не знаем количество шагов, но знаем условие)
    Часто используется в АТ для ожидания (например, «ждать, пока статус заказа не станет PAID»)

    int attempts = 0;
    while (attempts < 3) {
    System.out.println("Проверяем статус...");
    attempts++; // Важно не забыть менять переменную, иначе цикл станет бесконечным!
    */
        int attampt = 0;
        while (attampt  < 5) {
            attampt++;
            if (attampt == 3){
                System.out.println("SUCCESS");
                break;
            }
        }
    /*
    3. Цикл do-while (сначала делает, потом проверяет условие)
    Гарантированно выполнится хотя бы 1 раз, даже если условие сразу ложное.

    int count = 10;
    do {
    System.out.println("Выполнится один раз, хотя count уже 10");
    } while (count < 5);
    }
    */

    /*
    4. Управление циклом: break и continue
    • break — аварийный выход (полностью прерывает цикл, например, нашли нужный элемент в списке и дальше искать нет смысла).
    • continue — пропуск текущего шага (переходит сразу к следующей итерации, например, пропускаем заблокированного тестового юзера).
     */
    }
}
