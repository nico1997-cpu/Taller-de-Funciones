import java.util.Scanner;
public class EdadF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad;
        System.out.print("Ingresa Tu Edad\n");
        edad = sc.nextInt();
        System.out.print("La Persona ES Un: " + definicionDeEdad(edad) + "\nYa Que Tiene: " + edad);
    }
    public static String definicionDeEdad(int edad) {
        String definicion;
        if (edad < 0) {
            definicion = "Ingreso Un Dato No Valido";
            } else if (edad <= 12) {
            definicion = "Niño";
            } else if ((edad > 12) && (edad <= 17)) {
            definicion = "Adolescente";
            } else if ((edad >= 18) && (edad <= 59)) {
            definicion = "Adulto";
        } else {
            definicion = "Adulto mayor";
        }
            return definicion;
        }
}
