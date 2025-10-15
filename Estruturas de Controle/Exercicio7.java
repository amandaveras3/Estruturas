import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int mais50 = 0, contAltura = 0, menos40 = 0;
        double somaAlturas = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Idade: ");
            int idade = input.nextInt();
            System.out.print("Altura (m): ");
            double altura = input.nextDouble();
            System.out.print("Peso (kg): ");
            double peso = input.nextDouble();

            if (idade > 50) mais50++;
            if (idade >= 10 && idade <= 20) {
                somaAlturas += altura;
                contAltura++;
            }
            if (peso < 40) menos40++;
        }

        double mediaAltura = contAltura > 0 ? somaAlturas / contAltura : 0;
        double percMenos40 = (menos40 * 100.0 / 5);

        System.out.println("Pessoas com mais de 50 anos: " + mais50);
        System.out.printf("Média das alturas (10–20 anos): %.2f m%n", mediaAltura);
        System.out.printf("Porcentagem com peso < 40kg: %.2f%%%n", percMenos40);

        input.close();
    }
}