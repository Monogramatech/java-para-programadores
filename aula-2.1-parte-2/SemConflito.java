public class SemConflito {
    public static void main(String[] args) {
        Pessoa p = new Pessoa("Ana", 28);
        System.out.println(p.nome + ", " + p.idade);
    }
}

class Pessoa {
    String nome;
    int idade;

    // tela:SemConflito
    Pessoa(String n, int i) {
        nome = n;
        idade = i;
    }
    // tela:fim
}
