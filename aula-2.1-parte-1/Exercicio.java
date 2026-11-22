public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Pessoa a = new Pessoa();
        a.nome = "Ana";
        Pessoa b = new Pessoa();
        b.nome = "Ana";
        Pessoa c = a;
        c.nome = "Bia";
        System.out.println(a.nome);
        System.out.println(b.nome);
        System.out.println(a == c);
        // tela:fim
    }
}

class Pessoa {
    String nome;
    int idade;
}
