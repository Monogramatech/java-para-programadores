public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Par<String, Integer> p = new Par<>("Ana", 30);
        System.out.println(p);
        System.out.println(p.segundo() + 1);
        // tela:fim
    }
}

// tela:ExercicioTipo
record Par<A, B>(A primeiro, B segundo) {}
// tela:fim
