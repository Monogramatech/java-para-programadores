// tela:TudoLinha
import java.time.*;
// tela:fim

public class Tudo {
    public static void main(String[] args) {
        // tela:Tudo
        LocalDate dia = LocalDate.of(2026, 11, 22);
        DayOfWeek semana = dia.getDayOfWeek();
        System.out.println(semana);
        // tela:fim
    }
}
