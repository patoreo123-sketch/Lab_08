public class CtoFTableDisplay {
    static void main() {
        System.out.printf("%-10s | %-10s%n", "Celsius", "Fahrenheit");
        System.out.println("----------------------------");

        for (int i = -100; i<=100; i++) {
            double f = CtoF(i);
            System.out.printf("%-10d %-10.2f%n", i, f);
        }
    }
    public static double CtoF(double Celsius){
        return (Celsius * 9.0 / 5.0) + 32.0;
    }
}