public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Animal[] animais = { new Cachorro(), new Gato() };
        for (Animal a : animais) {
            a.som();
        }
        // tela:fim
    }
}

// tela:ExercicioDado
class Animal {
    public void som() { System.out.println("..."); }
}

class Cachorro extends Animal {
    @Override
    public void som() { System.out.println("Au au!"); }
}
// tela:fim

// tela:ExercicioGato
class Gato extends Animal {
    @Override
    public void som() { System.out.println("Miau!"); }
}
// tela:fim
