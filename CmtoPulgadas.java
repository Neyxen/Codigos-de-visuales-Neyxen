import java.util.Scanner;

public class CmtoPulgadas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa los números en cm:");

        double centimetros = scanner.nextDouble();
        double pulgadas = centimetros / 2.54;

        System.out.println("Resultado: " + pulgadas + " pulgadas");
    }
}
