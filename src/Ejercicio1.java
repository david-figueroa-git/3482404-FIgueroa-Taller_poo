import java.util.Scanner;

public class Ejercicio1 {

    public static void mostrarBienvenida() {
        System.out.println("Bienvenido al Instituto");...
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Presiona ENTER para continuar...");
        scanner.nextLine();

        mostrarBienvenida();

        scanner.close();
    }
}
