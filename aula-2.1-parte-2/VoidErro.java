public class VoidErro {
    public static void main(String[] args) {
        // tela:VoidErro
        Pessoa p = new Pessoa("Ana", 28);
        // tela:fim
    }
}

// tela:VoidErroClasse
class Pessoa {
    String nome;
    int idade;

    void Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
}
// tela:fim
