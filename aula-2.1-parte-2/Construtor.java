public class Construtor {
    public static void main(String[] args) {
        // tela:Construtor
        Pessoa p = new Pessoa("Ana", 28);
        System.out.println(p.nome + ", " + p.idade);
        // tela:fim
    }
}

// tela:ConstrutorClasse
class Pessoa {
    String nome;
    int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
}
// tela:fim
