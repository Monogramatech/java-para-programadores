public class Novo {
    public static void main(String[] args) {
        // tela:Novo
        Pessoa p = new Pessoa();
        System.out.println(p.nome);
        System.out.println(p.idade);
        // tela:fim
    }
}

class Pessoa {
    String nome;
    int idade;
}
