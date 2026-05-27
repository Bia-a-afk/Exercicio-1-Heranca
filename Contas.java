/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;

public class Contas {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);




        System.out.println("=== CONTA NORMAL ===");

        System.out.print("Nome do cliente: ");
        String nome1 = entrada.nextLine();

        System.out.print("Numero da conta: ");
        int numero1 = entrada.nextInt();

        System.out.print("Saldo inicial: ");
        double saldo1 = entrada.nextDouble();

        ContaBancaria conta1 =
                new ContaBancaria(nome1, numero1, saldo1);




        // Deposito
        System.out.print("Valor para depositar: ");
        double deposito1 = entrada.nextDouble();

        conta1.depositar(deposito1);




        // Saque
        System.out.print("Valor para sacar: ");
        double saque1 = entrada.nextDouble();

        conta1.sacar(saque1);




        // Mostrar dados
        System.out.println("\nDADOS DA CONTA:");

        conta1.mostrarDados();




        // LIMPAR BUFFER
        entrada.nextLine();




        System.out.println("\n=== CONTA POUPANCA ===");

        System.out.print("Nome do cliente: ");
        String nome2 = entrada.nextLine();

        System.out.print("Numero da conta: ");
        int numero2 = entrada.nextInt();

        System.out.print("Saldo inicial: ");
        double saldo2 = entrada.nextDouble();

        System.out.print("Dia do rendimento: ");
        int dia = entrada.nextInt();

        ContaPoupanca poupanca =
                new ContaPoupanca(nome2, numero2, saldo2, dia);




        // Taxa rendimento
        System.out.print("Digite a taxa de rendimento: ");
        double taxa = entrada.nextDouble();

        poupanca.calcularNovoSaldo(taxa);




        // Mostrar dados
        System.out.println("\nDADOS DA POUPANCA:");

        poupanca.mostrarDados();




        // LIMPAR BUFFER
        entrada.nextLine();




        System.out.println("\n=== CONTA ESPECIAL ===");

        System.out.print("Nome do cliente: ");
        String nome3 = entrada.nextLine();

        System.out.print("Numero da conta: ");
        int numero3 = entrada.nextInt();

        System.out.print("Saldo inicial: ");
        double saldo3 = entrada.nextDouble();

        System.out.print("Limite da conta: ");
        double limite = entrada.nextDouble();

        ContaEspecial especial =
                new ContaEspecial(nome3, numero3,
                        saldo3, limite);




        // Saque
        System.out.print("Valor para sacar: ");
        double saqueEspecial = entrada.nextDouble();

        especial.sacar(saqueEspecial);




        // Mostrar dados
        System.out.println("\nDADOS DA CONTA ESPECIAL:");

        especial.mostrarDados();




        entrada.close();
    }
}