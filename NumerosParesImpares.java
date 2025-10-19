public class NumerosParesImpares {
public static void main(String[] args){

int numero =1;
int contadorPares =0;
int contadorImpares = 0;
        while (contadorPares < 10 || contadorImpares < 10) {
            if (numero % 2 == 0 && contadorPares < 10) {
                System.out.println("Par: " + numero);
                contadorPares++;
            } else if (numero % 2 != 0 && contadorImpares < 10) {
                System.out.println("Impar: " + numero);
                contadorImpares++;
            }
            numero++;
        }
    }
}
