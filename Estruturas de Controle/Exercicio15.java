import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sim = 0, nao = 0, mulheresSim = 0, homens = 0, homensNao = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Sexo (M/F): ");
            char sexo = input.next().toUpperCase().charAt(0);
            System.out.print("Resposta (S/N): ");
            char resposta = input.next().toUpperCase().charAt(0);

            if (resposta == 'S') sim++;
            else if (resposta == 'N') nao++;

            if (sexo == 'F' && resposta == 'S') mulheresSim++;
            if (sexo == 'M') {
                homens++;
                if (resposta == 'N') homensNao++;
            }
        }

        double percHomensNao = homens > 0 ? (homensNao * 100.0 / homens) : 0;

        System.out.println("Total de SIM: " + sim);
        System.out.println("Total de NÃO: " + nao);
        System.out.println("Mulheres que disseram SIM: " + mulheresSim);
        System.out.printf("Porcentagem de homens que disseram NÃO: %.2f%%%n", percHomensNao);

        input.close();
    }
}