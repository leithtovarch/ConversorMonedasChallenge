import java.util.Scanner;

public class ConversorApp {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();
        int opcion = 0;

        String menu = """
                ***************************************************
                Sea bienvenido/a al Conversor de Moneda =]
                
                1) Dólar =>> Peso argentino
                2) Peso argentino =>> Dólar
                3) Dólar =>> Real brasileño
                4) Real brasileño =>> Dólar
                5) Dólar =>> Peso colombiano
                6) Peso colombiano =>> Dólar
                7) Salir
                Elija una opción válida:
                ***************************************************
                """;

        while (opcion != 7) {
            System.out.println(menu);
            opcion = lectura.nextInt();

            if (opcion == 7) {
                System.out.println("Saliendo del programa. ¡Gracias por usar el conversor!");
                break;
            }

            if (opcion < 1 || opcion > 7) {
                System.out.println("Opción no válida. Intente nuevamente.");
                continue;
            }

            System.out.println("Ingrese el valor que deseas convertir:");
            double cantidad = lectura.nextDouble();
            Moneda resultado = null;

            try {
                switch (opcion) {
                    case 1 -> resultado = consulta.buscarMoneda("USD", "ARS", cantidad);
                    case 2 -> resultado = consulta.buscarMoneda("ARS", "USD", cantidad);
                    case 3 -> resultado = consulta.buscarMoneda("USD", "BRL", cantidad);
                    case 4 -> resultado = consulta.buscarMoneda("BRL", "USD", cantidad);
                    case 5 -> resultado = consulta.buscarMoneda("USD", "COP", cantidad);
                    case 6 -> resultado = consulta.buscarMoneda("COP", "USD", cantidad);
                }

                if (resultado != null) {
                    System.out.printf("El valor de %.1f [%s] corresponde al valor final de %.2f [%s]\n\n",
                            cantidad, resultado.base_code(), resultado.conversion_result(), resultado.target_code());
                }
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
        lectura.close();
    }

}
