public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Pessoa p = new Pessoa("Ana", 28);
        System.out.println(p.nome + ", " + p.idade);
        // tela:fim
    }
}

// tela:GanchoClasse
class Pessoa {
    String nome;
    int idade;

    Pessoa(String nome, int idade) {
        nome = nome;
        idade = idade;
    }
}
// tela:fim
