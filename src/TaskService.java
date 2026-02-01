import java.time.Clock;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class TaskService {

    private final TaskRepository repo;
    private final Clock clock;

    public TaskService(TaskRepository repo, Clock clock){
        this.repo = repo;
        this.clock = clock;
    }

    public Task cadastrar(String titulo, String descricao, LocalDate deadLine, Status status){
        if(titulo == null || titulo.trim().length() < 5){
            throw new IllegalArgumentException ("título deve ter no mínimo 5 caracteres");
        }

        if(descricao == null) descricao = "";

        LocalDate hoje = LocalDate.now(clock);
        if(deadLine == null){
            throw new IllegalArgumentException("deadLine não pode estar no passado");
        }
        if(deadLine.isBefore(hoje)){
            throw new IllegalArgumentException("deadline é obrigatório");
        }

        Status statusFinal = (status == null) ? Status.PENDENTE : status;

        Task task = new Task(
            UUID.randomUUID(),
            titulo.trim(),
            descricao.trim(), 
            deadLine, 
            statusFinal
        );

        return repo.save(task);
    }

    public List<Task> listar(Status status){
        return repo.streamAll()
            .filter(t->status == null || t.status() == status)
            .sorted(Comparator.comparing(Task::deadLine))
            .toList();
    }

}
