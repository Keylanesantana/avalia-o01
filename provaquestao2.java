import java.util.Scanner;

public class provaquestao2 {
    public static void main(String[] args) {
        // Cria um objeto Scanner para receber a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário que digite a temperatura em Celsius
        System.out.print("Digite a temperatura em graus Celsius (°C): ");

        // Lê a temperatura digitada e armazena em uma variável
        double celsius = scanner.nextDouble();

        // Fecha o objeto Scanner para evitar vazamento de recursos
        scanner.close();

        // Calcula a conversão para Fahrenheit
        double fahrenheit = (celsius * 9 / 5) + 32;

        // Calcula a conversão para Kelvin
        double kelvin = celsius + 273.15;

        // Exibe os resultados na tela
        System.out.println("---");
        System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);
        System.out.println("---");
    }
}