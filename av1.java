import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        double somaBimestre1 = 0, somaBimestre2 = 0, somaBimestre3 = 0, somaBimestre4 = 0;

        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º bimestre: ");
            notas[i] = scanner.nextDouble();
        }

        // Calculando médias bimestrais
        double mediaBimestre1 = (notas[0] + notas[1]) / 2;
        double mediaBimestre2 = (notas[2] + notas[3]) / 2;
        double mediaBimestre3 = (notas[4] + notas[5]) / 2;
        double mediaBimestre4 = (notas[6] + notas[7]) / 2;

        // Calculando médias semestrais
        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2;

        // Calculando média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibindo resultados
        System.out.println("\nMédia Bimestral 1: " + mediaBimestre1);
        System.out.println("Média Bimestral 2: " + mediaBimestre2);
        System.out.println("Média Bimestral 3: " + mediaBimestre3);
        System.out.println("Média Bimestral 4: " + mediaBimestre4);
        System.out.println("Média Semestral 1: " + mediaSemestre1);
        System.out.println("Média Semestral 2: " + mediaSemestre2);
        System.out.println("Média Final: " + mediaFinal);

        scanner.close();
    }
}

