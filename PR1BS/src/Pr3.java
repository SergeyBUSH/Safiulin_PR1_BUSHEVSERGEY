import java.util.Scanner;
public class Pr3 {
    public static void main(String[] args) {
        System.out.println("Задание 3");
        Scanner in = new Scanner(System.in);
        System.out.printf("Введите количество яиц в холодильнике:");
        int egg_count =in.nextInt();
        if (egg_count > 3){
            System.out.println("Рекомендую приготовить омлет");
        }
        else {
            System.out.println("Рекомендую позавтракать бутербродами.");
        }
        System.out.println("Приятного аппетита");
    }
}
