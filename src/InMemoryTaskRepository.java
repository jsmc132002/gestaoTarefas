import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;

public class InMemoryTaskRepository implements TaskRepository{
    
    private final Map<UUID, Task> store = new ConcurrentHashMap<>();

    public Task save(Task task){
        store.put(task.id(), task);
        return task;
    }


    public Stream<Task> streamAll(){
        return store.values().stream();
    }
}
