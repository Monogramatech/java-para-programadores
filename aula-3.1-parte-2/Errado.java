public class Errado {
    public static void main(String[] args) {
        // tela:Errado
        Caixa<Integer> idade = new Caixa<>();
        idade.guardar("trinta");
        // tela:fim
    }
}

class Caixa<T> {
    private T conteudo;
    void guardar(T item) { conteudo = item; }
    T pegar() { return conteudo; }
}
