public class Parametro {
    // tela:Parametro
    static void aniversario(Pessoa p) {
        p.idade++;
    }

    public static void main(String[] args) {
        Pessoa a = new Pessoa("Ana", 28);
        aniversario(a);
        System.out.println(a.idade);
    }
    // tela:fim
}

class Pessoa {
    String nome;
    int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
}
