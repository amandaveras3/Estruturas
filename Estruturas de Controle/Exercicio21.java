import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] votos = new int[7]; // índices 1-6 válidos
        int codigo;

        do {
            System.out.print("Digite o código do voto (1-4, 5=nulo, 6=branco, 0=finalizar): ");
            codigo = input.nextInt();
            if (codigo >= 1 && codigo <= 6) votos[codigo]++;
        } while (codigo != 0);

        int total = 0;
        for (int i = 1; i <= 6; i++) total += votos[i];

        System.out.println("\nResultados:");
        for (int i = 1; i <= 4; i++)
            System.out.println("Candidato " + i + ": " + votos[i]);

        System.out.println("Nulos: " + votos[5]);
        System.out.println("Brancos: " + votos[6]);
        System.out.printf("%% Nulos: %.2f%%%n", votos[5] * 100.0 / total);
        System.out.printf("%% Brancos: %.2f%%%n", votos[6] * 100.0 / total);

        input.close();
    }
}