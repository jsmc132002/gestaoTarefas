import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public record Task( 
    UUID id, 
    String titulo, 
    String descricao, 
    LocalDate deadLine,
    Status status
){
    public Task{
        Objects.requireNonNull(id, "id obrigatório");
        Objects.requireNonNull(titulo, "titulo obrigatório");
        Objects.requireNonNull(descricao, "descrição obrigatória");
        Objects.requireNonNull(deadLine, "deadLine obrigatória");
        Objects.requireNonNull(status, "status obrigatório");

        if (titulo.isBlank()) throw new IllegalArgumentException("titulo não pode ser vazio");

        LocalDate hoje = LocalDate.now();
        if (deadLine.isBefore(hoje)){
            throw new IllegalArgumentException("deadLine não pode ser anterior a data atual.");
        }
    }
}


