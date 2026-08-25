import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio10 {

    static class Producto {

        String nombre;
        double precio;
        int cantidad;

        public Producto(String nombre, double precio, int cantidad) {
            this.nombre = nombre;
            this.precio = precio;
            this.cantidad = cantidad;
        }
    }

    public static void agregarProducto(ArrayList<Producto> productos, Scanner scanner) {

        System.out.print("Nombre del producto: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio del producto: ");
        double precio = scanner.nextDouble();

        System.out.print("Cantidad del producto: ");
        int cantidad = scanner.nextInt();

        scanner.nextLine();

        Producto producto = new Producto(nombre, precio, cantidad);

        productos.add(producto);

        System.out.println("Producto agregado correctamente.");
    }

    public static double calcularValorTotalInventario(ArrayList<Producto> productos) {

        double total = 0;

        for (int i = 0; i < productos.size(); i++) {

            Producto producto = productos.get(i);

            total = total + (producto.precio * producto.cantidad);
        }

        return total;
    }

    public static void mostrarInventario(ArrayList<Producto> productos) {

        System.out.println("\n===== INVENTARIO =====");

        for (int i = 0; i < productos.size(); i++) {

            Producto producto = productos.get(i);

            System.out.println("Producto: " + producto.nombre);
            System.out.println("Precio: $" + producto.precio);
            System.out.println("Cantidad: " + producto.cantidad);
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Producto> productos = new ArrayList<>();

        int opcion;

        do {

            System.out.println("\n===== MINI INVENTARIO =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Mostrar valor total");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    agregarProducto(productos, scanner);
                    break;

                case 2:
                    mostrarInventario(productos);
                    break;

                case 3:
                    double total = calcularValorTotalInventario(productos);
                    System.out.println("Valor total del inventario: $" + total);
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 4);

        scanner.close();
    }
}