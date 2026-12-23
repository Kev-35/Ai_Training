package ru.al_training.base_1.c_oop;

public class Part1_3_2_Constructer {
    String login, password, role;

    /*
    1. Если мы имеем более 2-х конструкторов, нужно обязательно создать пустой, что бы он работал
    2. Перегрузка - разные поля
    3. Можно использовать в новых конструкторах старые, чтобы не писать this
     */

    Part1_3_2_Constructer(String login, String password, String role) {
        this.login = login;
        this.password = password;
        this.role = role;
    }

    Part1_3_2_Constructer(String login, String password) {
        this(login, password, "USER");
    }

    Part1_3_2_Constructer() {
        this("guest", "12345", "GUEST");
    }

    void printUser() {
        System.out.printf("Логин = %s, пароль = %s, роль = %s%n", login, password, role);
    }
}

class Main {
    public static void main(String[] args) {
        {
            Part1_3_2_Constructer testUser1 = new Part1_3_2_Constructer();
            Part1_3_2_Constructer testUser2 = new Part1_3_2_Constructer("nak", "345", "AGENT");
            Part1_3_2_Constructer testUser3 = new Part1_3_2_Constructer("gak", "789779");

            testUser1.printUser();
            testUser2.printUser();
            testUser3.printUser();

        }
    }
}


