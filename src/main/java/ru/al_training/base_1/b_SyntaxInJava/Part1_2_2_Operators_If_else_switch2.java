package ru.al_training.base_1.b_SyntaxInJava;

public class Part1_2_2_Operators_If_else_switch2 {
    public static void main(String[] args) {
        // 1. if-else
        int responseTimeMs = 450;

        if (responseTimeMs < 200) {
            System.out.println("Отлично (быстрый ответ)");
        } else if (responseTimeMs <= 1000) {
            System.out.println("Нормально");
        } else {
            System.out.println("Медленно (нужна оптимизация)");
        }

        // 2. Ternarny
        boolean isPasswordCorrect = true; //(пароль верный)
        boolean isAccountBlocked = false; //(аккаунт заблокирован?)
        int userRoleCode = 1; //(1 — обычный пользователь, 2 — админ)

        boolean canLogin =
                ((isPasswordCorrect) &&
                        (!isAccountBlocked) &&
                        (userRoleCode == 1 || userRoleCode == 2));
        String message = (canLogin) ? "Вход выполнен" : "Доступ запрещён";
        System.out.println(message);
        System.out.println("___________________");

        // 3. Switch
        System.out.println(validateStatusCode(200)); // Должно вывести: OK
        System.out.println(validateStatusCode(201)); // Должно вывести: Created
        System.out.println(validateStatusCode(404)); // Должно вывести: Not Found
        System.out.println(validateStatusCode(500)); // Должно вывести: Internal Server Error
        System.out.println(validateStatusCode(999)); // Должно вывести: Unknown Status
    }

    public static String validateStatusCode(int code) {
        return switch (code) {
            case 200 -> "OK";
            case 201 -> "Created";
            case 404 -> "Not Found";
            case 500 -> "Internal Server Error";
            default -> "Unknown Status";
        };

    }

}
