import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int idade, cont = 0;
        double somaAlturas = 0;

        do {
            System.out.print("Digite a idade (0 ou menor para sair): ");
            idade = input.nextInt();
            if (idade <= 0) break;
            System.out.print("Altura (m): ");
            double altura = input.nextDouble();

            if (idade > 50) {
                somaAlturas += altura;
                cont++;
            }
        } while (idade > 0);

        if (cont > 0)
            System.out.printf("Média das alturas (>50 anos): %.2f m%n", somaAlturas / cont);
        else
            System.out.println("Nenhuma pessoa com mais de 50 anos.");

        input.close();
    }
}