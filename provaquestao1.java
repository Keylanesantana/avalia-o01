import java.util.Scanner;

public class provaquestao1 {

    public static void main(String[] args) {
        // Inicializa o objeto Scanner para receber entrada do usuário
        Scanner leitor = new Scanner(System.in);

        System.out.println("Sistema Escolar - Cálculo de Médias Anuais");
        System.out.println("-----------------------------------------");

        // Declaração das variáveis para armazenar as notas
        Double nota1, nota2, nota3, nota4, nota5, nota6, nota7, nota8;

        // Solicita e lê as 8 notas anuais
        System.out.print("Digite a 1ª nota: ");
        nota1 = leitor.nextDouble();
        System.out.print("Digite a 2ª nota: ");
        nota2 = leitor.nextDouble();
        System.out.print("Digite a 3ª nota: ");
        nota3 = leitor.nextDouble();
        System.out.print("Digite a 4ª nota: ");
        nota4 = leitor.nextDouble();
        System.out.print("Digite a 5ª nota: ");
        nota5 = leitor.nextDouble();
        System.out.print("Digite a 6ª nota: ");
        nota6 = leitor.nextDouble();
        System.out.print("Digite a 7ª nota: ");
        nota7 = leitor.nextDouble();
        System.out.print("Digite a 8ª nota: ");
        nota8 = leitor.nextDouble();

        // Calcula as médias bimestrais
        double mediaBimestre1 = (nota1 + nota2) / 2.0;
        double mediaBimestre2 = (nota3 + nota4) / 2.0;
        double mediaBimestre3 = (nota5 + nota6) / 2.0;
        double mediaBimestre4 = (nota7 + nota8) / 2.0;

        // Calcula as médias semestrais
        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2.0;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2.0;

        // Calcula a média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2.0;

        // Apresenta os resultados ao usuário
        System.out.println("\n--- Resultados ---");
        System.out.printf("Média 1º Bimestre: %.2f\n", mediaBimestre1);
        System.out.printf("Média 2º Bimestre: %.2f\n", mediaBimestre2);
        System.out.printf("Média 3º Bimestre: %.2f\n", mediaBimestre3);
        System.out.printf("Média 4º Bimestre: %.2f\n", mediaBimestre4);
        System.out.println("---");
        System.out.printf("Média 1º Semestre: %.2f\n", mediaSemestre1);
        System.out.printf("Média 2º Semestre: %.2f\n", mediaSemestre2);
        System.out.println("---");
        System.out.printf("Média Final: %.2f\n", mediaFinal);
        
        
        leitor.close();
    }
}

