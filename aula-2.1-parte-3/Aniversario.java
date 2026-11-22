public class Aniversario {
    public static void main(String[] args) {
        // tela:Aniversario
        Pessoa a = new Pessoa("Ana", 28);
        a.aniversario();
        System.out.println(a.idade);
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

    // tela:AniversarioMetodo
    void aniversario() {
        idade++;
    }
    // tela:fim
}
