import java.util.Scanner;

public class CalculoEnviosEcommerce {

    // 1. Función para validar el peso
    public static boolean validarPeso(double peso) {
        return peso > 0 && peso <= 50;
    }

    // 2. Función para calcular la tarifa base según el peso
    public static double calcularTarifaBase(double peso) {
        if (peso <= 1) {
            return 5.0;
        } else if (peso <= 5) {
            return 10.0;
        } else if (peso <= 20) {
            return 20.0;
        } else {
            return 50.0;
        }
    }

    // 3. Función para calcular recargo por distancia
    public static double calcularRecargoDistancia(int km) {
        if (km < 10) {
            return 0.0;
        } else if (km <= 50) {
            return 5.0;
        } else if (km <= 200) {
            return 15.0;
        } else {
            return 30.0;
        }
    }

    // 4. Función para calcular recargo por tipo de envío
    public static double calcularRecargoTipo(String tipo) {
        switch (tipo.toLowerCase()) {
            case "normal":
                return 0.0;
            case "express":
                return 15.0;
            case "prioritario":
                return 30.0;
            default:
                return -1.0; // Valor inválido
        }
    }

    // 5. Función para generar el resumen con guiones generados por for
    public static String generarResumen(double peso, int distancia, String tipo,
                                        double tarifaBase, double recargoDistancia,
                                        double recargoTipo) {
        // Calcular total
        double total = tarifaBase + recargoDistancia + recargoTipo;

        // Generar línea separadora con for
        String separador = "";
        for (int i = 0; i < 30; i++) {
            separador += "-";
        }

        // Construir el resumen
        String resumen = separador + "\n";
        resumen += "RESUMEN DEL ENVÍO\n";
        resumen += separador + "\n";
        resumen += String.format("Peso del paquete: %.2f kg\n", peso);
        resumen += String.format("Distancia: %d km\n", distancia);
        resumen += String.format("Tipo de envío: %s\n", tipo);
        resumen += separador + "\n";
        resumen += String.format("Tarifa base: $%.2f USD\n", tarifaBase);
        resumen += String.format("Recargo por distancia: $%.2f USD\n", recargoDistancia);
        resumen += String.format("Recargo por tipo: $%.2f USD\n", recargoTipo);
        resumen += separador + "\n";
        resumen += String.format("TOTAL FINAL: $%.2f USD\n", total);
        resumen += separador;

        return resumen;
    }

}