import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double totalVista = 0, totalPrazo = 0;

        for (int i = 1; i <= 15; i++) {
            System.out.print("Digite o tipo da transação (V/P): ");
            char tipo = input.next().toUpperCase().charAt(0);
            System.out.print("Digite o valor da transação: ");
            double valor = input.nextDouble();

            if (tipo == 'V') totalVista += valor;
            else if (tipo == 'P') totalPrazo += valor;
        }

        double totalGeral = totalVista + totalPrazo;
        double primeiraParcela = totalPrazo / 3;

        System.out.printf("Total à vista: R$ %.2f%n", totalVista);
        System.out.printf("Total a prazo: R$ %.2f%n", totalPrazo);
        System.out.printf("Total geral: R$ %.2f%n", totalGeral);
        System.out.printf("Valor da 1ª parcela das compras a prazo: R$ %.2f%n", primeiraParcela);

        input.close();
    }
}