public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Carro c = new Carro("Fusca", 1974);
        System.out.println(c.modelo + ", " + c.ano);
        // tela:fim
    }
}

// tela:Carro
class Carro {
    String modelo;
    int ano;

    Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }
}
// tela:fim
