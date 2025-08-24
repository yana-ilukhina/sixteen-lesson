package ru.itgirl.secondsp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Создать приложение, которое будет из консоли получать название дня недели на английском и выводить название дня недели на русском
        // Это не веб-серверное приложение, а консольное, именно как того просит задание
        Scanner sc = new Scanner(System.in); // Стоит ли прописать классу Scanner модификаторы доступа?
        System.out.print("Эта программа переведет название дня недели с английского на русский язык" +
                "\nПожалуйста введите день недели на английском (monday, tuesday, wednesday, thursday, friday, saturday, sunday): ");
        String dayOfWeek = sc.nextLine().toLowerCase();
        switch (dayOfWeek) {
            case ("monday") -> System.out.println("Перевод: Понедельник");
            case ("tuesday") -> System.out.println("Перевод: Вторник");
            case ("wednesday") -> System.out.println("Перевод: Среда");
            case ("thursday") -> System.out.println("Перевод: Четверг");
            case ("friday") -> System.out.println("Перевод: Пятница");
            case ("saturday") -> System.out.println("Перевод: Суббота");
            case ("sunday") -> System.out.println("Перевод: Воскресенье");
            default -> System.out.println("Вы ввели неверное слово. Для повторной попытки перезапустите программу");
        }
        sc.close();
    }
}