public class ContaBancaria {

    // Encapsulamento
    private String cliente;
    private int numeroConta;
    protected double saldo;

    // Construtor
    public ContaBancaria(String cliente, int numeroConta, double saldo) {

        this.cliente = cliente;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    // Sacar
    public void sacar(double valor) {

        if (saldo >= valor) {

            saldo -= valor;

            System.out.println("Saque realizado!");
        } else {

            System.out.println("Saldo insuficiente!");
        }
    }

    // Depositar
    public void depositar(double valor) {

        saldo += valor;

        System.out.println("Deposito realizado!");
    }

    // Mostrar dados
    public void mostrarDados() {

        System.out.println("Cliente: " + cliente);
        System.out.println("Numero da conta: " + numeroConta);
        System.out.println("Saldo: " + saldo);
    }
}