import java.util.Scanner;

public class Ejercicio9 {

    public static String clasificarNota(double nota) {

        if (nota < 3.0) {
            return "Reprobado";
        } else if (nota < 4.5) {
            return "Aprobado";
        } else {
            return "Excelente";
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la nota: ");
        double nota = scanner.nextDouble();

        String resultado = clasificarNota(nota);

        System.out.println("Resultado: " + resultado);

        scanner.close();
    }
}