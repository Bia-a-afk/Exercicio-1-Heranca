public class ContaPoupanca extends ContaBancaria {

    private int diaRendimento;

    // Construtor
    public ContaPoupanca(String cliente, int numeroConta,
                         double saldo, int diaRendimento) {

        super(cliente, numeroConta, saldo);

        this.diaRendimento = diaRendimento;
    }

    // Calcular rendimento
    public void calcularNovoSaldo(double taxa) {

        saldo += saldo * (taxa / 100);

        System.out.println("Novo saldo com rendimento: " + saldo);
    }
}