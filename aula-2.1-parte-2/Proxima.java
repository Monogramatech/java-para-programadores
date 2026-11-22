public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Pessoa p = new Pessoa("Ana", 28);
        System.out.println(p.descricao());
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

    String descricao() {
        return nome + ", " + idade + " anos";
    }
}
