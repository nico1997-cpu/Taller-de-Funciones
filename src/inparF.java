import java.util.Scanner;
public class inparF {
    public static void main(String[] args) {
        sumarp();
    }
        public static void sumarp() {
            Scanner sc = new Scanner(System.in);
            int decision;
            int peers=0;
            int odd=0;
            System.out.print("ingresa numero numeros por favor y El numero (0) para terminar\n");
            do {
                decision = sc.nextInt();
                if (decision % 2 != 0) {
                        odd = odd + 1;
                    } else
                        peers = peers + 1;
            }while (decision != 0);
            System.out.printf("Los Pares Son: "+peers+"\n"+"Los Impares Son: "+odd);
        }
}
