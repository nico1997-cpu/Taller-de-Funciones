import java.util.Scanner;
public class tablaM {
    public static void main(String[] args) {
        int tabla;
        int cantidad;
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa El Numero Para La Tabla\n");
        tabla = sc.nextInt();
        System.out.print("Ingrese Hasta Que Numero Quiere Multiplicar\n");
        cantidad = sc.nextInt();
        for(int n = 1; n != cantidad+1;n++){
            System.out.print(tabla + "x" + n + "=" + multiplicar(tabla,n));
            }
    }
        public static int multiplicar(int tabla,int numero){
            return tabla * numero;
        }
}