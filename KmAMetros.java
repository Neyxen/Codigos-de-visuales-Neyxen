import java.util.Scanner;

public class KmAMetros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa la cantidad en kilómetros:");

        double kilometros = scanner.nextDouble();
        double metros = kilometros * 1000;

        System.out.println("Resultado: " + metros + " metros");
    }
}
