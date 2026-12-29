public class Exercicio {
    public static void main(String[] args) {
        // tela:ExercicioChama
        Conta c = new Conta();
        c.depositar(100);
        c.bloquear();
        try {
            c.sacar(30);
        } catch (ContaBloqueadaException e) {
            System.out.println(
                "Saque negado: " + e.getMessage());
        }
        // tela:fim
    }
}

// tela:ExercicioClasse
class ContaBloqueadaException
        extends RuntimeException {
    public ContaBloqueadaException(
        String mensagem) {
        super(mensagem);
    }
}
// tela:fim

class SaldoInsuficienteException extends RuntimeException {
    private final double falta;

    public SaldoInsuficienteException(double falta) {
        super("faltam " + falta);
        this.falta = falta;
    }

    public double getFalta() { return falta; }
}

class Conta {
    private double saldo;
    private boolean bloqueada;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public void bloquear() { bloqueada = true; }

    // tela:Exercicio
    public void sacar(double valor) {
        if (bloqueada) {
            throw new ContaBloqueadaException(
                "conta bloqueada");
        }
        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                valor - saldo);
        }
        saldo -= valor;
    }
    // tela:fim
}
