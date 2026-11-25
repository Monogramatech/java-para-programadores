public class Instancia {
    public static void main(String[] args) {
        // tela:Instancia
        Pagavel p = new Pagavel();
        // tela:fim
        System.out.println(p.calcularTotal());
    }
}

interface Pagavel {
    double calcularTotal();
}
