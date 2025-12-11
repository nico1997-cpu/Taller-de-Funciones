import java.util.Scanner;
public class calificacionf {
    public static void main(String[] args) {
        calificacion();
    }
    public static void calificacion () {
        Scanner sc = new Scanner(System.in);
        int cat=-1;
        int opt;
        int pro=0;
        int suma=0;
        do {
            System.out.print("Ingrese una calificación (0-10) o -1 para terminar:\n");
            opt = sc.nextInt();
            if ((opt >= 0) && (opt <= 10)) {
                suma = suma + opt;
                pro++;
            }else{
                cat++;
            }
        }while (opt !=-1);
        double promedio = 0;
        if(pro > 0)
            promedio = suma / pro;
        System.out.print("El Promedio Es: "+ promedio +"\nCalificaciones invalidas: " + cat);
    }
}
