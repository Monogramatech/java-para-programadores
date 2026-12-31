public class SemValidar {
    static class Conta {
        private double saldo = 100;

        // tela:SemValidar
        void depositar(double valor) {
            saldo += valor;
        }
        // tela:fim

        double getSaldo() {
            return saldo;
        }
    }

    public static void main(String[] args) {
        Conta conta = new Conta();
        // tela:UsaDeposito
        conta.depositar(-500);
        System.out.println(conta.getSaldo());
        // tela:fim
    }
}
