package ru.al_training.base_1.a_Base;

import net.datafaker.Faker;

import java.util.Locale;
import java.util.Random;

public class Part1_1_2_DatafakerDemo {
    public static void main(String[] args) {
        Faker faker = new Faker(Locale.of("ru"), new Random(42));
        // Random - даёт ограничение

        String userName = faker.name().fullName();
        String emailAddress = faker.internet().emailAddress();
        String cellPhone = faker.phoneNumber().cellPhone();
        String city = faker.address().city();

        System.out.printf("ФИО пользователя = %s%n", userName);
        System.out.printf("Почта = %s%n", emailAddress);
        System.out.printf("Номер телефона = %s%n", cellPhone);
        System.out.printf("Город рождения = %s%n", city);

        /*
        Выбор из моего списка
        String randomRole = faker.options().option("ADMIN", "USER", "MODERATOR");
         */

        /*
        String json = faker.expression("#{json 'name','#{Name.firstName}','email','#{Internet.emailAddress}'}");
        Результат: {"name":"Иван","email":"ivan@example.com"}
         */

        /*
        Если по бизнес-логике паролю нужна минимум 1 заглавная буква и 1 спецсимвол, надёжнее дописать к сгенерированному паролю фиксированный суффикс (например, faker.internet().password() + "A1!"), чем надеяться на удачу и получить плавающий (flaky) тест.
         */
    }
}