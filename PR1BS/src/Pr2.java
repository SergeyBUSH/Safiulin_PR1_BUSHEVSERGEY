import java.util.Scanner;

public class Pr2 {
    public static void main(String[] args) {
        System.out.println("Задание 2");
        String weather;
        Scanner in = new Scanner(System.in);
        System.out.printf("Введите описаниеп погоды: ");//Дождь или Нет дождя
        weather = in.next();

        if (weather.equals("Дождь")) {
            System.out.println("Беру с собой зонт");
        } else {
            System.out.println("Иду на легке");
        }
        System.out.println("Люблю гулять!");
    }
}
