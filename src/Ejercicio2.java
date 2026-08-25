import java.util.Scanner;

public class Ejercicio2 {

    public static void saludarEstudiante(String nombre, int edad) {
        System.out.println("Hola " + nombre + ", tienes " + edad + " años.");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();

        saludarEstudiante(nombre, edad);

        scanner.close();
    }
}
