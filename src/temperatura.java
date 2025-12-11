import java.util.Scanner;
public class temperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc;
        System.out.print("1. Celsius a Fahrenheit\n");
        System.out.print("2. Fahrenheit a Celsius\n");
        System.out.print("3. Celsius a Kelvin\n");
        System.out.print("4. Kelvin a Celsius\n");
        System.out.print("Elija una opción:\n");
        opc = sc.nextInt();
        int temp = 0;
        switch (opc) {
                 case 1: {
                System.out.print("Ingrese temperatura en Celsius:\n");
                temp = sc.nextInt();
                int resultado = cel(temp);
                System.out.printf(temp + "C° es = " + "a " + resultado + "°F");
                 }
                 case 2:{
                System.out.print("Ingrese temperatura en Fahrenheit:\n");
                temp = sc.nextInt();
                int resultado = fah(temp);
                System.out.print(temp+"°F Es = "+ "a " + resultado + "°C");
                }
                case 3:{
                System.out.print("Ingrese temperatura en Celsius:\n");
                temp=sc.nextInt();
                double resultado = celAke(temp);
                System.out.print(temp+"°C Es = "+ "a " + resultado + " K");
                }
                case 4:{
                System.out.print("Ingrese temperatura en Kelvin:\n");
                temp=sc.nextInt();
                double resultado = kelvin(temp);
                System.out.print(temp+"K Es = "+ "a " + resultado+ "°C");
                }
                default: {
                System.out.print("Dato Invalido");
                }
        }
    }
    public static int cel(int celsius){
            return (celsius * 9/5) + 32;
        }
    public static int fah(int fahrenheit){
        return (fahrenheit - 32) * 5/9;
    }
    public static double celAke(int celsius){
        return celsius + 273.15;
    }
    public static double kelvin(int kelvin){
    return kelvin - 273.15;
    }
}