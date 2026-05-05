import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {

    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(String descricao) {
        tarefas.add(new Tarefa(descricao));
        System.out.println("Tarefa adicionada: " + descricao);
    }

    public Tarefa removerUltimaTarefa() {
        if (tarefas.isEmpty()) return null;

        Tarefa t = tarefas.remove(tarefas.size() - 1);
        System.out.println("Tarefa removida: " + t.getDescricao());
        return t;
    }

    public void restaurarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa restaurada: " + tarefa.getDescricao());
    }

    public void concluirTarefa(String descricao) {
        for (Tarefa t : tarefas) {
            if (t.getDescricao().equals(descricao)) {
                t.setConcluida(true);
                System.out.println("Tarefa concluída: " + descricao);
                return;
            }
        }
    }

    public void desfazerConclusao(String descricao) {
        for (Tarefa t : tarefas) {
            if (t.getDescricao().equals(descricao)) {
                t.setConcluida(false);
                System.out.println("Tarefa voltou para pendente: " + descricao);
                return;
            }
        }
    }

    public void listarTarefas() {
        System.out.println("\n=== LISTA FINAL ===");
        for (Tarefa t : tarefas) {
            System.out.println(t);
        }
    }
}