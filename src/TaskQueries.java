import java.time.LocalDate;
import java.util.List;


public class TaskQueries {
    public static List<Task> pendentesAte (TaskRepository repo, LocalDate data){
        return repo.streamAll()
            .filter(t -> t.status() == Status.PENDENTE)
            .filter(t -> !t.deadLine().isAfter(data))
            .toList();
    }
}
