public class Valida {
    static class Conta {
        private double saldo = 100;

        // tela:Valida
        void depositar(double valor) {
            if (valor <= 0) {
                throw new IllegalArgumentException(
                    "valor inválido: " + valor);
            }
            saldo += valor;
        }
        // tela:fim

        double getSaldo() {
            return saldo;
        }
    }

    public static void main(String[] args) {
        Conta conta = new Conta();
        // tela:UsaValida
        conta.depositar(-500);
        System.out.println(conta.getSaldo());
        // tela:fim
    }
}
