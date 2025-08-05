
import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Recebe a temperatura em Celsius
        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Realiza as conversões
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        double kelvin = celsius + 273.15;

        // Exibe os resultados
        System.out.println("\n--- Conversão de Temperatura ---");
        System.out.println("Temperatura original: " + celsius + " °C");
        System.out.println("Convertida para Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Convertida para Kelvin: " + kelvin + " K");
    }
}