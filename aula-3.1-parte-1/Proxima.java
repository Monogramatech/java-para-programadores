public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Caixa<String> caixa = new Caixa<>();
        caixa.guardar("Olá");
        System.out.println(caixa.pegar());
        // tela:fim
    }
}

// tela:ProximaTipo
class Caixa<T> {
    private T conteudo;
    void guardar(T item) { conteudo = item; }
    T pegar() { return conteudo; }
}
// tela:fim
