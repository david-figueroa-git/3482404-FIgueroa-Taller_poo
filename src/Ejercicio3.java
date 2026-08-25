import java.util.Scanner;

public class Ejercicio3 {

    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la base: ");
        double base = scanner.nextDouble();

        System.out.print("Ingresa la altura: ");
        double altura = scanner.nextDouble();

        double area = calcularAreaRectangulo(base, altura);

        System.out.println("El área del rectángulo es: " + area);

        scanner.close();
    }
}