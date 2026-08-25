import java.util.Scanner;

public class Ejercicio5 {

    public static double calcularPromedio(double nota1, double nota2) {
        return (nota1 + nota2) / 2;
    }

    public static double calcularPromedio(double[] notas) {

        double suma = 0;

        for (int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];
        }

        return suma / notas.length;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la primera nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Ingresa la segunda nota: ");
        double nota2 = scanner.nextDouble();

        double promedioDos = calcularPromedio(nota1, nota2);

        System.out.println("Promedio de las dos notas: " + promedioDos);

        System.out.print("¿Cuántas notas quieres ingresar? ");
        int cantidad = scanner.nextInt();

        double[] notas = new double[cantidad];

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingresa la nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        double promedioArray = calcularPromedio(notas);

        System.out.println("Promedio de todas las notas: " + promedioArray);

        scanner.close();
    }
}