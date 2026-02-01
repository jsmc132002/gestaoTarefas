import java.util.stream.Stream;

public interface TaskRepository {
    Task save (Task task);
    Stream<Task> streamAll();
}
