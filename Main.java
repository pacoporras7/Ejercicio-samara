import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int opcion;
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n====== MENU PRINCIPAL ======");
            System.out.println("1. Calcular IVA");
            System.out.println("2. Mostrar numeros pares hasta N");
            System.out.println("3. Generar numero aleatorio");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("\nIntroduce el precio sin IVA: ");
                    double precio = sc.nextDouble();
                    double iva = precio * 0.21;
                    double total = precio + iva;
                    System.out.println("IVA (21%): " + iva);
                    System.out.println("Precio total con IVA: " + total);
                    break;

                case 2:
                    System.out.print("\nIntroduce un numero: ");
                    int numero = sc.nextInt();
                    System.out.println("Numeros pares hasta " + numero + ":");
                    for (int i = 2; i <= numero; i += 2) {
                        System.out.print(i + " ");
                    }
                    System.out.println();
                    break;

                case 3:
                    int aleatorio = random.nextInt(10) + 1; // entre 1 y 100
                    System.out.println("\nTu numero aleatorio es: " + aleatorio);
                    break;

                case 4:
                    System.out.println("\nSaliendo del programa... ¡Hasta luego!");
                    continuar = false;
                    break;

                default:
                    System.out.println("\nOpcion no valida. Intenta de nuevo.");
            }
        }

        sc.close();
    }
}
