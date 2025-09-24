import java.util.Scanner;

public class AplicacaoEscolar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Calcular Médias Escolares");
            System.out.println("2. Conversor de Temperaturas");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    calcularMedias(scanner);
                    break;
                case 2:
                    conversorTemperaturas(scanner);
                    break;
                case 3:
                    System.out.println("Encerrando o programa.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 3);

        scanner.close();
    }

    // =========================
    // MÉTODO 1: CÁLCULO DE MÉDIAS
    // =========================
    public static void calcularMedias(Scanner scanner) {
        double[] notas = new double[8];

        System.out.println("\n--- Cálculo de Médias Escolares ---");

        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        double mediaBimestre1 = calcularMedia(notas[0], notas[1]);
        double mediaBimestre2 = calcularMedia(notas[2], notas[3]);
        double mediaBimestre3 = calcularMedia(notas[4], notas[5]);
        double mediaBimestre4 = calcularMedia(notas[6], notas[7]);

        double mediaSemestre1 = calcularMedia(mediaBimestre1, mediaBimestre2);
        double mediaSemestre2 = calcularMedia(mediaBimestre3, mediaBimestre4);

        double mediaFinal = calcularMedia(mediaSemestre1, mediaSemestre2);

        System.out.println("\n--- Resultados ---");
        System.out.printf("1º Bimestre: %.1f\n", mediaBimestre1);
        System.out.printf("2º Bimestre: %.1f\n", mediaBimestre2);
        System.out.printf("1º Semestre: %.1f\n", mediaSemestre1);
        System.out.printf("3º Bimestre: %.1f\n", mediaBimestre3);
        System.out.printf("4º Bimestre: %.1f\n", mediaBimestre4);
        System.out.printf("2º Semestre: %.1f\n", mediaSemestre2);
        System.out.printf("Média Final: %.1f\n", mediaFinal);
    }

    // Método auxiliar para calcular média de 2 números
    public static double calcularMedia(double n1, double n2) {
        return (n1 + n2) / 2;
    }

    // =========================
    // MÉTODO 2: CONVERSOR DE TEMPERATURAS
    // =========================
    public static void conversorTemperaturas(Scanner scanner) {
        System.out.println("\n--- Conversor de Temperaturas ---");
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        System.out.printf("Temperatura em Celsius: %.1f°C%n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.1f°F%n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K%n", kelvin);
    }
}
