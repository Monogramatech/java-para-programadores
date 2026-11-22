public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Pessoa a = new Pessoa();
        a.nome = "Ana";
        Pessoa b = a;
        b.nome = "Bia";
        System.out.println(a.nome);
        // tela:fim
    }
}

class Pessoa {
    String nome;
}
