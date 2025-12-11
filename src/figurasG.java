import java.util.Scanner;
public class figurasG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.print("=== CALCULADORA DE ÁREAS ===\n");
            System.out.print("1. Área del círculo\n");
            System.out.print("2. Área del rectángulo\n");
            System.out.print("3. Área del triángulo\n");
            opcion = sc.nextInt();
            if (opcion > 3){
                System.out.print("-----INGRESE UNA OPCION VALIDAD (1,2,3)-----\n");
            }
        }while (opcion > 3);
            switch (opcion) {
                case 1: {
                    System.out.print("Ingrese El Radio del Circulo\n");
                    double radio;
                    radio = sc.nextInt();
                    double area = areaCirculo(radio);
                    System.out.print("El Area del circulo es: " + area);
                    break;
                }
                case 2: {
                    double base;
                    double altura;
                    System.out.print("Ingrese la Base del Rectángulo:\n");
                    base = sc.nextDouble();
                    System.out.print("Ingrese la altura del Rectángulo:\n");
                    altura = sc.nextDouble();
                    System.out.print(areaRectangulo(base, altura));
                    break;
                }
                case 3: {
                    double base;
                    double altura;
                    System.out.print("Ingrese la Base del Triangulo");
                    base = sc.nextDouble();
                    System.out.print("Ingrese la Altura del Triangulo");
                    altura = sc.nextDouble();
                    System.out.print("El Area Del Triangulo:" + areaTriangulo(base, altura));
                    break;
                }
                default:
                    System.out.print("-----Ingresa una opcion Valida-----\n");
                    break;
            }
    }

    public static double areaCirculo(double radio) {
        double pi = 3.14159;
        return pi * radio * radio;
    }

    public static double areaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static double areaTriangulo(double base, double altura) {
        return (base * altura) / 2;
    }
}