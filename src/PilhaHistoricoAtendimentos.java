import java.util.Stack;

public class PilhaHistoricoAtendimentos {

    private Stack<Paciente> historico;

    public PilhaHistoricoAtendimentos() {
        this.historico = new Stack<>();
    }

    public void adicionarAoHistorico(Paciente p) {
        historico.push(p);
    }

    public Paciente verUltimoAtendido() {
        if (!historico.isEmpty()) {
            return historico.peek();
        }
        return null;
    }

    public void mostrarHistorico() {
        if (historico.isEmpty()) {
            System.out.println("\nNenhum paciente foi atendido ainda.");
        } else {
            System.out.println("\n--- Histórico de Atendimentos (Mais Recente Primeiro) ---");
            for (int i = historico.size() - 1; i >= 0; i--) {
                Paciente p = historico.get(i);
                System.out.println(p.exibirInfo());
            }
            System.out.println("---------------------------------------------------------");
        }
    }
}