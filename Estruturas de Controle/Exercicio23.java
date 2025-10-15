import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Novo Salário");
            System.out.println("2. Férias");
            System.out.println("3. Décimo Terceiro");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = input.nextInt();

            if (opcao == 4) break;

            System.out.print("Digite o salário atual: R$ ");
            double salario = input.nextDouble();

            switch (opcao) {
                case 1:
                    double novoSalario;
                    if (salario <= 350)
                        novoSalario = salario * 1.15;
                    else if (salario <= 600)
                        novoSalario = salario * 1.10;
                    else
                        novoSalario = salario * 1.05;
                    System.out.printf("Novo salário: R$ %.2f%n", novoSalario);
                    break;

                case 2:
                    double ferias = salario + (salario / 3);
                    System.out.printf("Valor das férias: R$ %.2f%n", ferias);
                    break;

                case 3:
                    System.out.print("Meses trabalhados (1–12): ");
                    int meses = input.nextInt();
                    double decimo = salario * meses / 12;
                    System.out.printf("Décimo terceiro: R$ %.2f%n", decimo);
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        input.close();
    }
}