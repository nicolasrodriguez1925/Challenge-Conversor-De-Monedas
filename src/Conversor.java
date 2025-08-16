import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Conversor {
    private final ApiConsulta apiConsulta = new ApiConsulta();
    private final Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        int opcion;
        do {
            exibirMenu();
            System.out.print("Elija una opción válida: ");  // 👉 Se queda en la misma línea
            opcion = scanner.nextInt();

            // Mostrar descripción de la opción seleccionada
            String descripcion = switch (opcion) {
                case 1 -> "Dólar ==> Peso argentino";
                case 2 -> "Peso argentino ==> Dólar";
                case 3 -> "Dólar ==> Real brasileño";
                case 4 -> "Real brasileño ==> Dólar";
                case 5 -> "Dólar ==> Peso colombiano";
                case 6 -> "Peso colombiano ==> Dólar";
                case 7 -> "Salir";
                default -> "Opción inválida";
            };
            System.out.println("Usted eligió: " + descripcion);

            // Ejecutar conversión solo si es válido
            switch (opcion) {
                case 1 -> convertir("USD", "ARS");
                case 2 -> convertir("ARS", "USD");
                case 3 -> convertir("USD", "BRL");
                case 4 -> convertir("BRL", "USD");
                case 5 -> convertir("USD", "COP");
                case 6 -> convertir("COP", "USD");
                case 7 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Intente de nuevo.");
            }

        } while (opcion != 7);
    }


    private void exibirMenu() {
        System.out.println("""
                ****************************************************
                Sea bienvenido/a al Conversor de Moneda =]
                
                1) Dólar ==> Peso argentino
                2) Peso argentino ==> Dólar
                3) Dólar ==> Real brasileño
                4) Real brasileño ==> Dólar
                5) Dólar ==> Peso colombiano
                6) Peso colombiano ==> Dólar
                7) Salir
                
                
                ****************************************************
                """);
    }

    private void convertir(String monedaBase, String monedaDestino) {
        System.out.print("Ingrese el monto a convertir: ");
        double monto = scanner.nextDouble();

        try {
            double tasa = apiConsulta.obtenerTasa(monedaBase, monedaDestino);
            double resultado = monto * tasa;

            // 👉 Formato latino (Colombia)
            NumberFormat formato = NumberFormat.getNumberInstance(new Locale("es", "CO"));
            formato.setMinimumFractionDigits(2);
            formato.setMaximumFractionDigits(2);

            String montoFormateado = formato.format(monto);
            String resultadoFormateado = formato.format(resultado);

            System.out.printf("%s %s = %s %s%n", montoFormateado, monedaBase, resultadoFormateado, monedaDestino);

        } catch (Exception e) {
            System.out.println("Error al obtener datos: " + e.getMessage());
        }
    }
}

