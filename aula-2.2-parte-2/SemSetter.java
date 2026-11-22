public class SemSetter {
    public static void main(String[] args) {
        // tela:SemSetter
        Conta c = new Conta("Ana");
        c.setTitular("Bia");
        // tela:fim
    }
}

class Conta {
    private String titular;

    public Conta(String titular) { this.titular = titular; }

    public String getTitular() { return titular; }
}
