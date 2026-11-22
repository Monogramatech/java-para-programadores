public class Contador {
    public static void main(String[] args) {
        // tela:Contador
        new Pessoa("Ana");
        new Pessoa("Bia");
        new Pessoa("Caio");
        System.out.println(Pessoa.total);
        // tela:fim
    }
}

// tela:ContadorClasse
class Pessoa {
    static int total;
    String nome;

    Pessoa(String nome) {
        this.nome = nome;
        total++;
    }
}
// tela:fim
