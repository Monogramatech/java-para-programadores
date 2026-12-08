public class Anonima {
    public static void main(String[] args) {
        // tela:Anonima
        Pagavel brinde = new Pagavel() {
            @Override
            public double calcularTotal() { return 0; }
        };
        System.out.println(brinde.calcularTotal());
        System.out.println(brinde.getClass().getName());
        // tela:fim
    }
}

interface Pagavel {
    double calcularTotal();
}
