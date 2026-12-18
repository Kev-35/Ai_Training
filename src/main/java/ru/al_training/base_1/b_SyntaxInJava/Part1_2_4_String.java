package ru.al_training.base_1.b_SyntaxInJava;

public class Part1_2_4_String {
    public static void main(String[] args) {
        /*
        String в Java — это неизменяемый (immutable) ссылочный тип данных,
        который представляет собой последовательность символов
        и хранится в специальной области памяти (String Pool)

        Неизменяемость (Immutability)
        Созданную строку в Java невозможно изменить.
        Когда ты вызываешь любой метод (например, toUpperCase() или replace()),
        Java не меняет старую строку, а создаёт в памяти абсолютно новый объект String.

        Выжимка: топ-10 методов String (80–90% всех задач в QA)
        Вот список главных методов String в виде обычного построчного списка без таблиц:
        • equals() — проверяет точное совпадение текста (кнопки, заголовка, статуса).
            Пример: actualTitle.equals("Личный кабинет")
        • equalsIgnoreCase() — сравнивает текст без учёта регистра букв.
            Пример: "active".equalsIgnoreCase("ACTIVE") → true
        • contains() — проверяет, есть ли внутри длинного текста нужная фраза.
            Пример: errorMsg.contains("Неверный пароль")
        • startsWith() / endsWith() — проверяет начало или конец строки (протокол ссылки, расширение файла, префикс).
            Пример: url.startsWith("https://")
        • strip() (или trim()) — обрезает случайные пробелы по краям текста, взятого со страницы.
            Пример: "  Иван  ".strip() → "Иван"
        • replace() — удаляет или заменяет лишние символы (пробелы, значки валют, скобки).
            Пример: "1 500 ₽".replace(" ", "") → "1500₽"
        • split() — разрезает строку по разделителю на массив кусков.
            Пример: "200:OK".split(":") → {"200", "OK"}
        • substring() — вырезает часть строки по индексам символов.
            Пример: "ID: 775".substring(4) → "775"
        • isBlank() — проверяет, что строка пустая или состоит только из пробелов.
            Пример: "   ".isBlank() → true
        • length() — возвращает количество символов в строке (для проверки лимитов полей).
            Пример: "password123".length() → 11
         */

        //Задачка 1.
        String productPriceRaw = "  Цена: 4 250 ₽  ";
        System.out.println(productPriceRaw);

        productPriceRaw = productPriceRaw
                .strip() // убирает пробелы по краям
                .replace("Цена: ", "") //что убираем, что ставим в замен
                .replace(" ", "")
                .replaceAll("[^0-9]", ""); //регулярное выражение - шаблон (что может быть)
        int productPriceInt = Integer.parseInt(productPriceRaw);
        System.out.printf("%d%n", productPriceInt);

        String cartTotalRaw = "Итого к оплате: 8 500 руб.";
        cartTotalRaw = cartTotalRaw
                .replaceAll("[^0-9]", "");
        System.out.println(cartTotalRaw);
        System.out.println(Double.parseDouble(cartTotalRaw));
        System.out.println("\n");

        //Задачка 2.
        String paymentUrl = "https://shop.example.ru/orders/ORDER-84920/pay?currency=RUB";

        boolean paymentStartWith = paymentUrl.startsWith("https://");

        int startId = paymentUrl.indexOf("ORDER-") + "ORDER-".length();      // 37
        int endId = paymentUrl.indexOf("/", startId);                    // 42
        String orderId = paymentUrl.substring(startId, endId);               // "84920"
        System.out.println(orderId);

        boolean isRub = paymentUrl.contains("RUB");

        if (paymentStartWith && isRub) {
            System.out.printf("Заказ №%s готов к оплате в валюте RUB", orderId);
        } else {
            System.out.println("Ошибка");
        }
    }
}
