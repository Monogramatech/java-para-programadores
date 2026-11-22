public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Conta c = new Conta();
        c.saldo = -500;
        System.out.println(c.saldo);
        // tela:fim
    }
}

// tela:GanchoClasse
class Conta {
    double saldo;
}
// tela:fim
