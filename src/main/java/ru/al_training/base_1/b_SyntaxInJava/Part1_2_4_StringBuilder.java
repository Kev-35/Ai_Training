package ru.al_training.base_1.b_SyntaxInJava;

public class Part1_2_4_StringBuilder {
    public static void main(String[] args) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] logs = {"ERROR: Login failed", "WARN: Slow network", "ERROR: 500 Internal Server Error", "INFO: Test finished", "ERROR: Button not found"};
        for (String log : logs) {
            if (log.startsWith("ERROR")) {
                stringBuilder
                        .append(log) // добавляет всё в конец строки (записывая в буфер)
                        .append("\n");
                        //.reverse(); // разворачиват все символы
            }
        }
        System.out.println(stringBuilder.toString()); // toString() — преобразует накопленный буфер в обычную неизменяемую строку String
        System.out.println(stringBuilder.length()); // length() — возвращает текущее количество символов
        System.out.println(stringBuilder.substring(7,12)); // substring(int start) / substring(int start, int end) —
        // возвращает новую строку String// из указанного диапазона, не меняя сам StringBuilder
        System.out.println(stringBuilder.insert(6,"ХУ")); // insert(int index, obj) — вставляет данные в указанную позицию
        // со сдвигом остальных символов вправо.

        //Сравнение StringBuilder и StringBuffer
        // Главное отличие заключается в потокобезопасности (синхронизации) и скорости работы: StringBuffer синхронизирован
        // и безопасен для многопоточной среды, а StringBuilder — нет, поэтому он работает быстрее.

        /*
        Синхронизирован (synchronized) означает, что в один момент времени только один поток выполнения может работать с методом или объектом, а остальные потоки ждут своей очереди.

        Зачем это нужно (простыми словами)

        Представь, что два потока одновременно вызывают append() у одного и того же объекта:
        • Без синхронизации (StringBuilder): потоки могут «перебить» друг друга. Один поток начал записывать символы, второй влез в середину процесса — в итоге данные перемешаются, часть букв потеряется или возникнет ошибка выхода за границы массива.
        • С синхронизацией (StringBuffer): первый поток «закрывает дверь на ключ» (захватывает монитор объекта), спокойно дописывает свою строку и «открывает дверь». Только после этого заходит второй поток и делает свою работу.
         */


    }
}
