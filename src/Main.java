import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    
    private static final DateTimeFormatter FORMATADOR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public static void main(String[] args) throws Exception {
        TaskRepository repo = new InMemoryTaskRepository();
        TaskService service = new TaskService(repo, Clock.systemDefaultZone());
        System.out.println(LocalDate.now());
        Scanner sc = new Scanner(System.in);

        while(true){
            imprimirMenu();
            
            int opcao = lerInteiro(sc, "Escolha uma Opcao: ");

            switch(opcao){
                case 1 -> cadastrar(sc, service);
                case 2 -> listar(service);
                case 3 -> filtrarPorStatus(sc, service);
                case 0 -> {
                    System.out.println("Saindo...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Opção invalida. Tente Novamente");
            }
        }
    }




    private static void imprimirMenu(){
        System.out.println("======================");
        System.out.println("Gerenciador de Tarefas");
        System.out.println("======================");
        System.out.println("1) Cadastrar Tarefa");
        System.out.println("2) Listar todas");
        System.out.println("3) Filtrar por status");
        System.out.println("0) Sair");
        System.out.println("======================");
    }




    private static void cadastrar (Scanner sc, TaskService service){
        System.out.println("Cadastro de Tarefa");

        String titulo = lerTexto(sc, "Título: ");
        String descricao = lerTexto(sc, "Descrição: ");
        LocalDate deadLine = lerData(sc, "DeadLine: ");

        Status status = lerStatus(sc);

        try {
            Task criada = service.cadastrar(titulo, descricao, deadLine, status);
            System.out.println("Tarefa cadastrada com sucesso!");
            System.out.println(criada);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }




    private static void listar(TaskService service){
        System.out.println(" Lista de Tarefas (Ordenadas Por Deadline)");
        
        List <Task> tarefas = service.listar(null);
        imprimirTarefas(tarefas);
    }




    public static void filtrarPorStatus(Scanner sc, TaskService service){
        System.out.println("Filtrar Tarefas por Status");

        Status status = lerStatus(sc);

        List<Task> tarefas = service.listar(status);
        imprimirTarefas(tarefas);
    }
 
    

    
       
    public static void imprimirTarefas(List<Task> tarefas) {
        if (tarefas.isEmpty()){
            System.out.println("Nenhuma Tarefa Cadastrada");
            return;
        }


        tarefas.forEach( t -> {
            System.out.println( "++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
            System.out.println("DeadLine: " + t.deadLine().format(FORMATADOR) + " Título: " + t.titulo() + " Status: " + t.status());
            System.out.println("Descrição: " + t.descricao());
            System.out.println("ID: " + t.id());
        });


        System.out.println("-------------------------------");
        System.out.println("Total: " + tarefas.size());
    }




    private static int lerInteiro(Scanner sc, String msg){
        while (true) {
            System.out.print(msg);
            String entrada = sc.nextLine().trim();
            try{
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e){
                System.out.println("Entrada Inválida");
            }
        }
    }




    private static String lerTexto(Scanner sc, String msg){
        while (true) {
            System.out.print(msg);
            String texto = sc.nextLine();
            
            if (texto != null && !texto.trim().isEmpty()){
                return texto.trim();
            }
            System.out.println("Campo Obrigatório. Tente Novamente.");
        }
    }




    private static LocalDate lerData(Scanner sc, String msg){
        while (true) {
            System.out.print(msg);
            String entrada = sc.nextLine().trim();
            
            try{
                return LocalDate.parse(entrada, FORMATADOR);
            } catch (DateTimeParseException e) {
                System.out.println("Data Inválida. Utilize o formato dd/MM/aaaa");
            }
        }
    }




    private static Status lerStatus (Scanner sc){
        System.out.println("Escolha o Status da Tarefa:");
        System.out.println("1) Pendente");
        System.out.println("2) Em Andamento");
        System.out.println("3) Concluído");

        while (true) {
            int op = lerInteiro(sc, "Status: ");
            return switch (op) {
                case 1 -> Status.PENDENTE;
                case 2 -> Status.EM_ANDAMENTO;
                case 3 -> Status.CONCLUIDO;

                default -> {
                    System.out.println("opção inválida. Escolha 1, 2 ou 3");
                    yield null;
                }
            };
        }

    }

}
