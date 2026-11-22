public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Conta c = new Conta();
        c.saldo = -500;
        System.out.println(c.saldo);
        // tela:fim
    }
}

class Conta {
    double saldo;
}
