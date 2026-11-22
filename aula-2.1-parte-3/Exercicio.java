public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Carro a = new Carro("Fusca", 1974);
        Carro b = new Carro("Gol", 1995);
        Carro c = new Carro("Uno", 2010);
        System.out.println(a.descricao());
        System.out.println(b.descricao());
        System.out.println(c.descricao());
        // tela:fim
    }
}

class Carro {
    String modelo;
    int ano;

    Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    // tela:CarroMetodo
    String descricao() {
        return modelo + ", " + ano;
    }
    // tela:fim
}
