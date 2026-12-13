public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Caixa<String> nome = new Caixa<>();
        nome.guardar("Ana");
        Caixa<Integer> idade = new Caixa<>();
        idade.guardar(30);
        System.out.println(nome.pegar().toUpperCase());
        System.out.println(idade.pegar() + 1);
        // tela:fim
    }
}

// tela:GanchoTipo
class Caixa<T> {
    private T conteudo;
    void guardar(T item) { conteudo = item; }
    T pegar() { return conteudo; }
}
// tela:fim
