import java.time.LocalDate;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        AgendaEventos agendaEventos = new AgendaEventos();

        agendaEventos.adicionarEvento(LocalDate.parse("2025-10-25"),"Evento2", Set.of("Atração1","Atração2","Atração3"));
        agendaEventos.adicionarEvento(LocalDate.parse("2025-09-22"),"Evento1", Set.of("Atração3","Atração4"));
        agendaEventos.adicionarEvento(LocalDate.parse("2025-10-23"),"Evento5", Set.of("Atração5"));
        agendaEventos.adicionarEvento(LocalDate.parse("2025-10-28"),"Evento3", Set.of("Atração6","Atração7","Atração8"));
        agendaEventos.adicionarEvento(LocalDate.parse("2025-05-05"),"Evento4", Set.of("Atração9","Atração10","Atração11","Atração12"));

        agendaEventos.agendaEventosMap.forEach((d, e) -> System.out.println(d +" - "+ e.getNome()+" - "+e.getAtracao()));
        System.out.println();

        agendaEventos.exibirAgenda().forEach((d, e) -> System.out.println(d +" - "+ e.getNome()+" - "+e.getAtracao()));;
        System.out.println();

        agendaEventos.obterProximoEvento();
    }
}
