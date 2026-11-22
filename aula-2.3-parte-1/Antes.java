public class Antes {
    public static void main(String[] args) {
        // tela:Antes
        Poupanca p = new Poupanca(" ");
        System.out.println(p.getTitular());
        // tela:fim
    }
}

class Conta {
    private String titular;

    public Conta(String titular) { this.titular = titular; }
    public String getTitular() { return titular; }
}

// tela:AntesPoupanca
class Poupanca extends Conta {
    public Poupanca(String titular) {
        if (titular.isBlank()) titular = "sem titular";
        super(titular);
    }
}
// tela:fim
