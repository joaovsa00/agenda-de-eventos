import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class AgendaEventos {
    public final Map<LocalDate, Evento> agendaEventosMap;

    public AgendaEventos() {
        this.agendaEventosMap = new HashMap<>();
    }

    public void adicionarEvento(LocalDate data, String nome, Set<String> atracao){
        agendaEventosMap.put(data, new Evento(nome, atracao));
    }

    public Map<LocalDate, Evento> exibirAgenda(){
        /*Map<LocalDate, Evento> agendaEventosMapAsc = new TreeMap<>(new Comparator<LocalDate>() {
            @Override
            public int compare(LocalDate o1, LocalDate o2) {
                return o1.compareTo(o2);
            }
        });*/

        //Map<LocalDate, Evento> agendaEventosMapAsc = new TreeMap<>((d1, d2) -> d1.compareTo(d2));

        //Map<LocalDate, Evento> agendaEventosMapAsc = new TreeMap<>(LocalDate::compareTo);

        //agendaEventosMapAsc.putAll(agendaEventosMap);

        return new TreeMap<>(agendaEventosMap);
    }

    public void obterProximoEvento(){
        LocalDate dataAtual = LocalDate.now();
        LocalDate dataProximoEvento = null;
        Evento proximoEvento = null;

        Map<LocalDate, Evento> agendaEventosMapAsc = exibirAgenda();

        if (!agendaEventosMapAsc.isEmpty()) {
            for (Map.Entry<LocalDate, Evento> entry : agendaEventosMapAsc.entrySet()) {
                if (entry.getKey().isEqual(dataAtual) ||
                        entry.getKey().isAfter(dataAtual)) {
                    dataProximoEvento = entry.getKey();
                    proximoEvento = entry.getValue();
                    break;
                }
            }
        }

        if (proximoEvento != null) {
            System.out.println("O próximo evento é : " + proximoEvento.getNome() + " - " + proximoEvento.getAtracao() + " em: " + dataProximoEvento);
        }else{
            System.out.println("Não há evento próximo");
        }
    }
}
