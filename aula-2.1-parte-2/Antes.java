public class Antes {
    public static void main(String[] args) {
        // tela:Antes
        Pessoa a = new Pessoa();
        a.nome = "Ana";
        a.idade = 28;
        // tela:fim
        System.out.println(a.nome + ", " + a.idade);
    }
}

class Pessoa {
    String nome;
    int idade;
}
