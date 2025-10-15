import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int contIdadePeso = 0, contAltura = 0, contOlhosA = 0, contRuivoNaoAzul = 0;
        double somaIdades = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.print("Idade: ");
            int idade = input.nextInt();
            System.out.print("Peso (kg): ");
            double peso = input.nextDouble();
            System.out.print("Altura (m): ");
            double altura = input.nextDouble();
            System.out.print("Cor dos olhos (A/P/V/C): ");
            char olhos = input.next().toUpperCase().charAt(0);
            System.out.print("Cor dos cabelos (P/C/L/R): ");
            char cabelo = input.next().toUpperCase().charAt(0);

            if (idade > 50 && peso < 60) contIdadePeso++;
            if (altura < 1.5) {
                somaIdades += idade;
                contAltura++;
            }
            if (olhos == 'A') contOlhosA++;
            if (cabelo == 'R' && olhos != 'A') contRuivoNaoAzul++;
        }

        double mediaIdades = contAltura > 0 ? somaIdades / contAltura : 0;
        System.out.println("Pessoas com idade >50 e peso <60kg: " + contIdadePeso);
        System.out.printf("Média das idades (altura <1,5m): %.2f%n", mediaIdades);
        System.out.printf("Porcentagem de olhos azuis: %.2f%%%n", (contOlhosA * 100.0 / 6));
        System.out.println("Ruivos sem olhos azuis: " + contRuivoNaoAzul);

        input.close();
    }
}