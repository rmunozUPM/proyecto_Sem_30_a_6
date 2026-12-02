package proyecto_Sem_30_a_6;


import java.util.Scanner;
import java.util.Random;

public class hola {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int opcion;
        double total = 0;
        int pedidos = 0;

        System.out.println("================================");
        System.out.println("      BIENVENIDO A JAVA CAFE");
        System.out.println("================================");

        String nombre;

        System.out.print("Introduce tu nombre: ");
        nombre = sc.nextLine();

        do {

            System.out.println("\nHola " + nombre + ", que deseas?");
            System.out.println("1. Cafe - 2 euros");
            System.out.println("2. Te - 1.50 euros");
            System.out.println("3. Chocolate - 2.50 euros");
            System.out.println("4. Zumo - 2 euros");
            System.out.println("5. Ver cuenta");
            System.out.println("6. Salir");

            System.out.print("\nSelecciona una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    total += 2;
                    pedidos++;
                    System.out.println("Has pedido un cafe.");
                    break;

                case 2:
                    total += 1.50;
                    pedidos++;
                    System.out.println("Has pedido un te.");
                    break;

                case 3:
                    total += 2.50;
                    pedidos++;
                    System.out.println("Has pedido un chocolate.");
                    break;

                case 4:
                    total += 2;
                    pedidos++;
                    System.out.println("Has pedido un zumo.");
                    break;

                case 5:
                    System.out.println("\n----- TU CUENTA -----");
                    System.out.println("Pedidos: " + pedidos);
                    System.out.println("Total: " + total + " euros");
                    break;

                case 6:
                    System.out.println("Calculando factura...");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 6);

        // Aplicar descuento aleatorio
        int descuento = random.nextInt(11);

        double ahorro = total * descuento / 100;
        double precioFinal = total - ahorro;

        System.out.println("\n============================");
        System.out.println("       FACTURA FINAL");
        System.out.println("============================");

        System.out.println("Cliente: " + nombre);
        System.out.println("Productos: " + pedidos);
        System.out.println("Precio original: " + total + " euros");
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Ahorro: " + ahorro + " euros");
        System.out.println("TOTAL A PAGAR: " + precioFinal + " euros");

        System.out.println("============================");
        System.out.println("Gracias por visitarnos!");

        sc.close();
    }
}
