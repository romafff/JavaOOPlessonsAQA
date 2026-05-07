public class Main {
    public static void main(String[] args) {
    Meters m = new Meters(1.3);
    Centimeters c = new Centimeters(39.2);
    Inches i = new Inches(15.6);

        System.out.println("1.3 m");
        System.out.println("В метрах: " + m.toMeters());
        System.out.println("В сантиметрах: " + m.toCentimeters());
        System.out.println("В дюмах: " + m.toInches());

        System.out.println("\n39.2 cm");
        System.out.println("В Цельсиях: " + c.toMeters());
        System.out.println("В Кельвинах: " + c.toCentimeters());
        System.out.println("В Фаренгейтах: " + c.toInches());

        System.out.println("\n15.6 inch");
        System.out.println("В Цельсиях: " + i.toMeters());
        System.out.println("В Кельвинах: " + i.toCentimeters());
        System.out.println("В Фаренгейтах: " + i.toInches());

    }
}
