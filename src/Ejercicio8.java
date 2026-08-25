import java.util.Scanner;

public class Ejercicio8 {

    public static int[] generarTablaMultiplicar(int numero) {

        int[] tabla = new int[10];

        for (int i = 0; i < tabla.length; i++) {
            tabla[i] = numero * (i + 1);
        }

        return tabla;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número: ");
        int numero = scanner.nextInt();

        int[] tabla = generarTablaMultiplicar(numero);

        System.out.println("Tabla del " + numero + ":");

        for (int i = 0; i < tabla.length; i++) {
            System.out.println(numero + " x " + (i + 1) + " = " + tabla[i]);
        }

        scanner.close();
    }
}
