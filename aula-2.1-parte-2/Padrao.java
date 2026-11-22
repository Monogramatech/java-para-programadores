public class Padrao {
    public static void main(String[] args) {
        // tela:Padrao
        Pessoa p = new Pessoa();
        // tela:fim
        System.out.println(p.nome + ", " + p.idade);
    }
}

// tela:PadraoClasse
class Pessoa {
    String nome;
    int idade;
}
// tela:fim
