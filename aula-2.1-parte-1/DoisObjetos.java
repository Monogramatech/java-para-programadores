public class DoisObjetos {
    public static void main(String[] args) {
        // tela:DoisObjetos
        Pessoa a = new Pessoa();
        a.nome = "Ana";
        Pessoa b = new Pessoa();
        b.nome = "Ana";
        System.out.println(a == b);
        System.out.println(a.equals(b));
        // tela:fim
    }
}

class Pessoa {
    String nome;
    int idade;
}
