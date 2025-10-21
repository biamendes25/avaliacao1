import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] notas = new double[8];

        // Entrada das 8 notas anuais
        System.out.println("=== Sistema Escolar ===");
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a " + (i + 1) + "ª nota: ");
            notas[i] = input.nextDouble();
        }

        // Cálculo das médias bimestrais (cada 2 notas formam um bimestre)
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Cálculo das médias semestrais (cada semestre tem 2 bimestres)
        double mediaSemestre1 = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        double mediaSemestre2 = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Cálculo da média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibição dos resultados
        System.out.println("\n=== Resultados ===");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº bimestre: %.2f%n", (i + 1), mediasBimestrais[i]);
        }

        System.out.printf("Média do 1º semestre: %.2f%n", mediaSemestre1);
        System.out.printf("Média do 2º semestre: %.2f%n", mediaSemestre2);
        System.out.printf("Média final anual: %.2f%n", mediaFinal);

        // Situação do aluno
        if (mediaFinal >= 7) {
            System.out.println("Situação: Aprovado ✅");
        } else if (mediaFinal >= 5) {
            System.out.println("Situação: Recuperação ⚠️");
        } else {
            System.out.println("Situação: Reprovado ❌");
        }

        input.close();
    }
}
