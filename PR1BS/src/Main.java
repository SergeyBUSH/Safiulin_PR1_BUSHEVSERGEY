public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        double rubles = 30002.7;
        double rateUSD =78.5;
        double dollars= rubles/rateUSD;
        System.out.println(String.format("У вас на счету %s рублей. В долларах это %s долларов. Так держать!", rubles, dollars));
    }
}