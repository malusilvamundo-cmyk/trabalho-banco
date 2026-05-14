import java.util.Scanner;
import model.Conta;
import model.Titular;
import model.ContaCorrente;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o nome do titular da conta: ");
        String nomeJose = input.nextLine();
        System.out.println("Digite o CPF do titular: ");
        String cpfJose = input.nextLine();
        System.out.println("Digite o telefone do titular: ");
        String foneJose = input.nextLine();
        Titular titularJose = new Titular(nomeJose, cpfJose, foneJose);
        System.out.println("Digite o número da conta de " + nomeJose + ":");
        String numeroJose = input.nextLine();
        System.out.println("Digite o saldo da conta de " + nomeJose + ":");
        double saldoJose = input.nextDouble();
        input.nextLine();
        Conta jose = new ContaCorrente(numeroJose, titularJose, saldoJose, 1500.0);
        System.out.println(jose);
        System.out.println("\nDigite o nome do titular da conta: ");
        String nomePedro = input.nextLine();
        System.out.println("Digite o CPF do titular: ");
        String cpfPedro = input.nextLine();
        System.out.println("Digite o telefone do titular: ");
        String fonePedro = input.nextLine();
        Titular titularPedro = new Titular(nomePedro, cpfPedro, fonePedro);
        System.out.println("Digite o número da conta de " + nomePedro + ":");
        String numeroPedro = input.nextLine();
        System.out.println("Digite o saldo da conta de " + nomePedro + ":");
        double saldoPedro = input.nextDouble();
        Conta pedro = new ContaCorrente(numeroPedro, titularPedro, saldoPedro, 500.0);
        System.out.println(pedro);
        System.out.println("\n--- Realizando transferência de R$ 200,00 de Pedro para José ---");
        pedro.transferir(200.0, jose);

        // Exibe saldos finais
        System.out.println("\nSaldo final de José: R$ " + jose.getSaldo());
        System.out.println("Saldo final de Pedro: R$ " + pedro.getSaldo());

        input.close();
    }
}