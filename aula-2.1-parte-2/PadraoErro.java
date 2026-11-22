public class PadraoErro {
    public static void main(String[] args) {
        // tela:PadraoErro
        Pessoa p = new Pessoa();
        // tela:fim
    }
}

class Pessoa {
    String nome;
    int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
}
