import java.util.Scanner;

public class GerenciadorClinica {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FilaDeAtendimento fila = new FilaDeAtendimento();
        PilhaHistoricoAtendimentos historico = new PilhaHistoricoAtendimentos();
        int opcao = 0;

        while (opcao != 5) {
            exibirMenu();

            while (!scanner.hasNextInt()) {
                System.out.println("\nOpção inválida! Por favor, digite um número entre 1 e 5.");
                scanner.next();
                exibirMenu();
            }
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("\nDigite o nome do paciente: ");
                String nome = scanner.nextLine();

                int idade = -1;
                System.out.print("Digite a idade do paciente: ");
                while (idade < 0) {
                    while (!scanner.hasNextInt()) {
                        System.out.print("Idade inválida. Por favor, digite um número inteiro: ");
                        scanner.next();
                    }
                    idade = scanner.nextInt();
                    if (idade < 0) {
                        System.out.print("A idade não pode ser negativa. Digite novamente: ");
                    }
                }
                scanner.nextLine();

                System.out.print("Digite o sintoma do paciente: ");
                String sintoma = scanner.nextLine();

                Paciente novoPaciente = new Paciente(nome, idade, sintoma);
                fila.adicionarPaciente(novoPaciente);
                System.out.println("\nPaciente '" + nome + "' adicionado à fila com sucesso!");

            } else if (opcao == 2) {
                if (fila.estaVazia()) {
                    System.out.println("\nNão há pacientes na fila para atender.");
                } else {
                    Paciente pacienteAtendido = fila.atenderPaciente();
                    historico.adicionarAoHistorico(pacienteAtendido);
                    System.out.println("\nPaciente atendido com sucesso:");
                    System.out.println(pacienteAtendido.exibirInfo());
                }

            } else if (opcao == 3) {
                fila.mostrarFila();

            } else if (opcao == 4) {
                historico.mostrarHistorico();

            } else if (opcao == 5) {
                System.out.println("\nSaindo do sistema");
                continue;

            } else {
                System.out.println("\nOpção inválida! Por favor, escolha uma opção entre 1 e 5.");
            }

            pressionarEnterParaContinuar(scanner);
        }

        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("\n\n===================================================");
        System.out.println("           Gerenciamento da Clínica");
        System.out.println("===================================================");
        System.out.println("1. Adicionar novo paciente à fila");
        System.out.println("2. Atender próximo paciente");
        System.out.println("3. Exibir fila de atendimento");
        System.out.println("4. Exibir histórico de atendimentos");
        System.out.println("5. Sair");
        System.out.println("===================================================");
        System.out.print("Escolha uma opção: ");
    }

    private static void pressionarEnterParaContinuar(Scanner scanner) {
        System.out.print("\nPressione Enter para voltar ao menu...");
        scanner.nextLine();
    }
}