/*
Em um banco, para se cadastrar uma conta bancária, é necessário informar o número da conta, o nome do
titular da conta, e o valor de depósito inicial que o titular depositou ao abrir a conta. Este valor de depósito
inicial, entretanto, é opcional, ou seja: se o titular não tiver dinheiro a depositar no momento de abrir sua
conta, o depósito inicial não será feito e o saldo inicial da conta será, naturalmente, zero.
Importante: uma vez que uma conta bancária foi aberta, o número da conta nunca poderá ser alterado. Já
o nome do titular pode ser alterado (pois uma pessoa pode mudar de nome por ocasião de casamento, por
exemplo).
Por fim, o saldo da conta não pode ser alterado livremente. É preciso haver um mecanismo para proteger
isso. O saldo só aumenta por meio de depósitos, e só diminui por meio de saques. Para cada saque
realizado, o banco cobra uma taxa de $ 5.00. Nota: a conta pode ficar com saldo negativo se o saldo não for
suficiente para realizar o saque e/ou pagar a taxa.
Você deve fazer um programa que realize o cadastro de uma conta, dando opção para que seja ou não
informado o valor de depósito inicial. Em seguida, realizar um depósito e depois um saque, sempre
mostrando os dados da conta após cada operação.
*/

import java.util.Locale;
import java.util.Scanner;

import entities.Bank;

public class ApplicationBank {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Número da conta: ");
        int Account = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome do Cliente: ");
        String name = sc.nextLine();

        System.out.print("Existe um depósito inicial? (S/N)");
        char option = sc.next().toUpperCase().charAt(0);
        double initialDeposit;
        Bank bank;

        if (option == 'S') {
            System.out.print("Valor de deposito: ");
            initialDeposit = sc.nextDouble();
            bank = new Bank(Account, name, initialDeposit);

        } else if (option == 'N') {
            bank = new Bank(Account, name);

        } else {
            System.out.println("Opção inválida! ");
            sc.close();
            return;
        }
        System.out.println();
        System.out.println("Dados Da Conta:");
        System.out.println(bank);
        System.out.println();

        System.out.print("Entre com valor do deposito: ");
        double depositAmount = sc.nextDouble();
        bank.deposit(depositAmount);
        printAccountData(bank);
        System.out.println();

        System.out.print("Insira um valor de retirada: ");
        double withdrawAmount = sc.nextDouble();
        bank.withdraw(withdrawAmount);
        printAccountData(bank);

        sc.close();
    }

    public static void printAccountData(Bank bank) {
        System.out.println("Dados da conta atualizados:");
        System.out.println(bank);
    }
}
