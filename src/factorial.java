import java.util.Scanner;
public class factorial{
    public static void main(String[] args) {
        int numero;
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un Numero Entero Positivo\n");
        numero = sc.nextInt();
        if (numero <= 0) {
            System.out.print("Dato Erroneo Ingrese Un Numero Valido");
        }else if (numero > 0){
                System.out.print("El resultado es: " + factorial(numero));
            }

        }
        public static long factorial(int numero){
            long res = 1;
            for(int fac =1;fac <= numero;fac++){
                res *= fac;
            }return res;

        }
    }

