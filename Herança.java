public class Herança{

    public static void main(String[] args) {
        Conta c1 = new Conta("Alayne", 0);
        ContaPoupanca c2 = new ContaPoupanca("Leonardo", 0, 0.5);
        ContaCorrente c3 = new ContaCorrente("Maria", 0, 1000);

        c1.depositar(100);
        c2.depositar(100);
        c3.depositar(100);

        c1.mostrarSaldo();
        c2.mostrarSaldo();
        c3.mostrarSaldo();

        c1.sacar(50);
        c2.sacar(50);
        c3.sacar(50);

        c1.mostrarSaldo();
        c2.mostrarSaldo();
        c3.mostrarSaldo();

        c2.aplicarJuros();
        c2.mostrarSaldo();
    }
}

class Conta {
    private final String titular;
    private double saldo;

    public Conta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Titular: " + titular + ", Saldo: " + saldo);
    }
}

class ContaPoupanca extends Conta {
    private final double taxaJuros;

    public ContaPoupanca(String titular, double saldo, double taxaJuros) {
        super(titular, saldo);
        this.taxaJuros = taxaJuros;
    }

    public void aplicarJuros() {
        double juros = getSaldo() * taxaJuros / 100;
        depositar(juros);
    }

    @Override
    public void mostrarSaldo() {
        super.mostrarSaldo();
        System.out.println("Taxa de Juros: " + taxaJuros + "%");
    }
}

class ContaCorrente extends Conta {
    private final double limite;

    public ContaCorrente(String titular, double saldo, double limite) {
        super(titular, saldo);
        this.limite = limite;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= getSaldo() + limite) {
            super.sacar(valor);
        } else {
            System.out.println("Saldo insuficiente para saque, mesmo com o limite.");
        }
    }

    @Override
    public void mostrarSaldo() {
        super.mostrarSaldo();
        System.out.println("Limite: " + limite);
    }
}