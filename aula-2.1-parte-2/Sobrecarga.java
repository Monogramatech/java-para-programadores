public class Sobrecarga {
    public static void main(String[] args) {
        // tela:Sobrecarga
        Pessoa a = new Pessoa("Ana", 28);
        Pessoa b = new Pessoa("Bia");
        System.out.println(a.nome + ", " + a.idade);
        System.out.println(b.nome + ", " + b.idade);
        // tela:fim
    }
}

// tela:SobrecargaClasse
class Pessoa {
    String nome;
    int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
    Pessoa(String nome) {
        this(nome, 0);
    }
}
// tela:fim
