public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        ContaBonus c = new ContaBonus("Caio");
        System.out.println(c.getTitular() + ": " + c.getSaldo());
        // tela:fim
    }
}

class Conta {
    private String titular;
    private double saldo;

    public Conta(String titular) { this.titular = titular; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
}

// tela:ExercicioClasse
class ContaBonus extends Conta {
    public ContaBonus(String titular) {
        super(titular);
        depositar(10);
    }
}
// tela:fim
