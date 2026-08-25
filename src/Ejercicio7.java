import java.util.Scanner;

public class Ejercicio7 {

    public static double calcularPromedioClase(double[] calificaciones) {

        double suma = 0;

        for (int i = 0; i < calificaciones.length; i++) {
            suma = suma + calificaciones[i];
        }

        return suma / calificaciones.length;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuántos estudiantes hay? ");
        int cantidad = scanner.nextInt();

        double[] calificaciones = new double[cantidad];

        for (int i = 0; i < calificaciones.length; i++) {
            System.out.print("Ingresa la calificación del estudiante " + (i + 1) + ": ");
            calificaciones[i] = scanner.nextDouble();
        }

        double promedio = calcularPromedioClase(calificaciones);

        System.out.println("El promedio de la clase es: " + promedio);

        scanner.close();
    }
}