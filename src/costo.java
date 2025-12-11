import java.util.Scanner;
public class costo {
    public static void main(String[] args) {
        double cost;
        Scanner sc = new Scanner(System.in);
        System.out.print("INGRESE EL VALOR DE LA COMPRA PARA PODER DARLE SU DESCUENTO\n");
        cost = sc.nextDouble();
        System.out.print("El VALOR APAGAR ES: $ "+ discount(cost));
    }
    public static double discount (double cost){
       double end = 0;
        if(cost> 100000){
        end = cost * 0.15;
       }else if(cost >= 50000){
            end=cost *0.10;
        }else {
            end = cost * 0.05;
        }
        return cost - end;
    }
}
