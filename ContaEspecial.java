public class ContaEspecial extends ContaBancaria {

    private double limite;

    // Construtor
    public ContaEspecial(String cliente, int numeroConta,
                         double saldo, double limite) {

        super(cliente, numeroConta, saldo);

        this.limite = limite;
    }

    // Sobrescrita do método sacar
    @Override
    public void sacar(double valor) {

        if ((saldo + limite) >= valor) {

            saldo -= valor;

            System.out.println("Saque realizado!");
        } else {

            System.out.println("Limite insuficiente!");
        }
    }
}