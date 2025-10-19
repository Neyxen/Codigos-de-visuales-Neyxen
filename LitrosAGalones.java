import java.util.Scanner;

public class LitrosAGalones {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa la cantidad en litros:");

        double litros = scanner.nextDouble();
        double galones = litros * 0.264172;

        System.out.println("Resultado: " + galones + " galones");
    }
}
	