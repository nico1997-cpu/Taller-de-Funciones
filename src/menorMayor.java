import java.util.Scanner;
public class menorMayor {
    public static void main(String[] args) {
        numeroMenorOMayor();
    }
    public static void numeroMenorOMayor() {
        Scanner sc = new Scanner(System.in);
        int mayor = 0;
        int menor = 0;
        boolean primernu = true;
        int numero;
        System.out.print("Ingrese numeros enteros si quiere que de resultado indique el = 0");
        do {
            numero = sc.nextInt();
            if (primernu == true) {
                mayor = numero;
                menor = numero;
                primernu = false;
            } else if (numero > mayor) {
                mayor = numero;
            } else if ((numero < menor) && (numero > 0)) {
                menor = numero;
            }
        } while (numero > 0);
        if (primernu == false) {
            System.out.print("El Numero Mejor Es: " + menor + "\nEl Numero Mayor  Es:" + mayor);
        } else {
            System.out.print("No se ingresaron Numero");
        }
    }
}