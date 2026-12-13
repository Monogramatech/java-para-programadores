public class Primitivo {
    public static void main(String[] args) {
        // tela:Primitivo
        Caixa<int> idade = new Caixa<>();
        // tela:fim
    }
}

class Caixa<T> {
    private T conteudo;
    void guardar(T item) { conteudo = item; }
    T pegar() { return conteudo; }
}
