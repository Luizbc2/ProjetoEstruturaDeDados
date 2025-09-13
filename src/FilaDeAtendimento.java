import java.util.LinkedList;

public class FilaDeAtendimento {

    private LinkedList<Paciente> fila;

    public FilaDeAtendimento() {
        this.fila = new LinkedList<>();
    }

    public void adicionarPaciente(Paciente p) {
        fila.addLast(p);
    }

    public Paciente atenderPaciente() {
        if (!estaVazia()) {
            return fila.removeFirst();
        }
        return null;
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public void mostrarFila() {
        if (estaVazia()) {
            System.out.println("\nA fila de atendimento está vazia.");
        } else {
            System.out.println("\n--- Fila de Atendimento Atual ---");
            for (Paciente paciente : fila) {
                System.out.println(paciente.exibirInfo());
            }
            System.out.println("---------------------------------");
        }
    }
}