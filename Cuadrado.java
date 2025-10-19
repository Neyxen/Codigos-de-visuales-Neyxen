import java.util.Scanner;

public class Cuadrado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el lado del cuadrado:");

        double lado = scanner.nextDouble();
        double perimetro = 4 * lado;
        double area = lado * lado;

        System.out.println("Perímetro: " + perimetro);
        System.out.println("Área: " + area);
    }
}
