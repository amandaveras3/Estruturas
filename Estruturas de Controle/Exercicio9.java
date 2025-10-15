import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double somaIdades = 0;
        int contPesoAltura = 0, contIdadeAltura = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Idade: ");
            int idade = input.nextInt();
            System.out.print("Peso (kg): ");
            double peso = input.nextDouble();
            System.out.print("Altura (m): ");
            double altura = input.nextDouble();

            somaIdades += idade;
            if (peso > 90 && altura < 1.5) contPesoAltura++;
            if (idade >= 10 && idade <= 30 && altura > 1.9) contIdadeAltura++;
        }

        System.out.printf("Média das idades: %.2f%n", (somaIdades / 10));
        System.out.println("Pessoas com peso >90kg e altura <1.5m: " + contPesoAltura);
        System.out.printf("Porcentagem (10–30 anos e >1.9m): %.2f%%%n", (contIdadeAltura * 100.0 / 10));

        input.close();
    }
}