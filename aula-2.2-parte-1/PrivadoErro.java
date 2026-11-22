public class PrivadoErro {
    public static void main(String[] args) {
        // tela:PrivadoErro
        Conta c = new Conta();
        c.saldo = -500;
        // tela:fim
    }
}

// tela:PrivadoErroClasse
class Conta {
    private double saldo;
}
// tela:fim
