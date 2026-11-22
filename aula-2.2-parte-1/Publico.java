public class Publico {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.saldo = -500;
        System.out.println(c.saldo);
    }
}

// tela:Publico
class Conta {
    public double saldo;
}
// tela:fim
