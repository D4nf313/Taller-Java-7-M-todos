import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Pedir y validar peso
        double peso;
        do {
            System.out.print("Ingrese el peso del paquete en kg (0-50): ");
            peso = scanner.nextDouble();
            scanner.nextLine(); // Limpiar buffer

            if (!CalculoEnviosEcommerce.validarPeso(peso)) {
                System.out.println("Error: El peso debe ser mayor a 0 y menor o igual a 50 kg.");
            }
        } while (!CalculoEnviosEcommerce.validarPeso(peso));

        // 2. Pedir distancia
        int distancia;
        System.out.print("Ingrese la distancia de entrega en km: ");
        distancia = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        // 3. Pedir y validar tipo de envío
        String tipo;
        double recargoTipo;
        do {
            System.out.print("Ingrese el tipo de envío (normal/express/prioritario): ");
            tipo = scanner.nextLine();
            recargoTipo = CalculoEnviosEcommerce.calcularRecargoTipo(tipo);

            if (recargoTipo == -1.0) {
                System.out.println("Error: Tipo de envío no válido. Use: normal, express o prioritario.");
            }
        } while (recargoTipo == -1.0);

        // 4. Calcular valores intermedios
        double tarifaBase = CalculoEnviosEcommerce.calcularTarifaBase(peso);
        double recargoDistancia = CalculoEnviosEcommerce.calcularRecargoDistancia(distancia);

        // 5. Generar y mostrar resumen
        String resumen = CalculoEnviosEcommerce.generarResumen(peso, distancia, tipo,
                tarifaBase, recargoDistancia, recargoTipo);

        System.out.println("\n" + resumen);

        scanner.close();
    }
    }
