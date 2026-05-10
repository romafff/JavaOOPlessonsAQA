public class Main {
    public static void main(String[] args) {
    Meters m = new Meters(1.0);
    Centimeters c = new Centimeters(100.0);
    Inches i = new Inches(12.6);

        System.out.println("\n1.0 m");
        System.out.println("В метрах: " + m.toMeters());
        System.out.println("В сантиметрах: " + m.toCentimeters());
        System.out.println("В дюймах: " + m.toInches());

        System.out.println("\n100.0 cm");
        System.out.println("В метрах: " + c.toMeters());
        System.out.println("В сантиметрах: " + c.toCentimeters());
        System.out.println("В дюймах: " + c.toInches());

        System.out.println("\n12.6 дюймов");
        System.out.println("В метрах: " + i.toMeters());
        System.out.println("В сантиметрах: " + i.toCentimeters());
        System.out.println("В дюймах: " + i.toInches());

    }
}
