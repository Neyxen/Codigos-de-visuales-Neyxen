import java.util.Scanner;

public class CelsiusAFahrenheit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa la temperatura en grados Celsius:");

        double celsius = scanner.nextDouble();
        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Resultado: " + fahrenheit + " °F");
    }
}
