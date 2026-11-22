public class Metodo {
    public static void main(String[] args) {
        // tela:Metodo
        Pessoa a = new Pessoa("Ana", 28);
        Pessoa b = new Pessoa("Bia", 31);
        System.out.println(a.descricao());
        System.out.println(b.descricao());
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

    // tela:Descricao
    String descricao() {
        return nome + ", " + idade + " anos";
    }
    // tela:fim
}
