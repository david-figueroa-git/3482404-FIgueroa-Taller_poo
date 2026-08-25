import java.util.Scanner;

public class Ejercicio6 {

    static class Estudiante {

        double nota;

        public Estudiante(double nota) {
            this.nota = nota;
        }

        public void mostrarBoletin() {
            System.out.println("La nota del estudiante es: " + this.nota);
        }
    }

    public static double compararNotas(double n1, double n2) {

        if (n1 > n2) {
            return n1;
        } else {
            return n2;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la nota del estudiante: ");
        double nota = scanner.nextDouble();

        Estudiante estudiante = new Estudiante(nota);

        estudiante.mostrarBoletin();

        System.out.print("Ingresa la primera nota para comparar: ");
        double n1 = scanner.nextDouble();

        System.out.print("Ingresa la segunda nota para comparar: ");
        double n2 = scanner.nextDouble();

        double mayor = compararNotas(n1, n2);

        System.out.println("La nota mayor es: " + mayor);

        scanner.close();
    }
}