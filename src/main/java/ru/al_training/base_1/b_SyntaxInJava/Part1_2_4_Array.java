package ru.al_training.base_1.b_SyntaxInJava;

public class Part1_2_4_Array {
    public static void main(String[] args) {

        // 1. Одномерные массивы (Arrays)
        int[] statusCodes = {200, 404, 500};
        String[] roles = {"Chrome", "Firefox", "Safari"};
        int[] results = new int[3];


        // Длина массива (без круглых скобок!)
        int size = roles.length; // roles.length - 1 последний элемент массива
        System.out.println(size);


        //2. Цикл for-each (удобный перебор массива). Когда нам не нужны индексы (0, 1, 2), а нужно просто пройтись по всем элементам по очереди:
        for (String role : roles) {
            System.out.println("Проверяем роль: " + role);
        }
        System.out.println(" ");

        //3. Просто перебор через for
        for (int i = 0; i < roles.length; i++) {
            System.out.println("Индекс " + i + ": " + roles[i]);
        }
    }
}
