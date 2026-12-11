public class CaixaObject {
    public static void main(String[] args) {
        // tela:CaixaObject
        Caixa caixa = new Caixa();
        caixa.guardar("Olá");
        Integer numero = (Integer) caixa.pegar();
        // tela:fim
    }
}

// tela:CaixaObjectTipo
class Caixa {
    private Object conteudo;
    void guardar(Object item) { conteudo = item; }
    Object pegar() { return conteudo; }
}
// tela:fim
