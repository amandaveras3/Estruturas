import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] faixa = new int[5];
        for (int i = 1; i <= 8; i++) {
            System.out.print("Digite a idade da pessoa " + i + ": ");
            int idade = input.nextInt();

            if (idade <= 15) faixa[0]++;
            else if (idade <= 30) faixa[1]++;
            else if (idade <= 45) faixa[2]++;
            else if (idade <= 60) faixa[3]++;
            else faixa[4]++;
        }

        int total = 8;
        System.out.println("\nQuantidade por faixa etária:");
        for (int i = 0; i < faixa.length; i++)
            System.out.println("Faixa " + (i + 1) + ": " + faixa[i]);

        System.out.printf("Porcentagem até 15 anos: %.2f%%%n", (faixa[0] * 100.0 / total));
        System.out.printf("Porcentagem acima de 60 anos: %.2f%%%n", (faixa[4] * 100.0 / total));

        input.close();
    }
}