import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PortalRH portal = new PortalRH();

        int opcao;

        do {
            System.out.println("\n===== PORTAL RH =====");
            System.out.println("1 - Criar funcionário");
            System.out.println("2 - Registrar ponto");
            System.out.println("3 - Listar funcionários");
            System.out.println("4 - Buscar funcionário");
            System.out.println("5 - Remover funcionário");
            System.out.println("6 - Listar registros");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.println("Tipo de funcionário:");
                    System.out.println("1 - GERENTE");
                    System.out.println("2 - COORDENADOR");
                    System.out.println("3 - ANALISTA");
                    System.out.println("4 - ASSISTENTE");
                    System.out.println("5 - ESTAGIARIO");

                    int tipoEscolhido = scanner.nextInt();
                    scanner.nextLine();

                    TipoFuncionario tipo = null;

                    switch (tipoEscolhido) {
                        case 1:
                            tipo = TipoFuncionario.GERENTE;
                            break;
                        case 2:
                            tipo = TipoFuncionario.COORDENADOR;
                            break;
                        case 3:
                            tipo = TipoFuncionario.ANALISTA;
                            break;
                        case 4:
                            tipo = TipoFuncionario.ASSISTENTE;
                            break;
                        case 5:
                            tipo = TipoFuncionario.ESTAGIARIO;
                            break;
                        default:
                            System.out.println("Tipo inválido.");
                    }

                    if (tipo != null) {
                        Funcionario funcionario =
                                new Funcionario(id, nome, tipo);

                        portal.adicionarFuncionario(funcionario);

                        System.out.println("Funcionário cadastrado com sucesso!");
                    }

                    break;

                case 2:

                    try {
                        System.out.print("ID do funcionário: ");
                        int idPonto = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Data (AAAA-MM-DD): ");
                        LocalDate data =
                                LocalDate.parse(scanner.nextLine());

                        System.out.print("Hora de entrada (HH:MM): ");
                        LocalTime entrada =
                                LocalTime.parse(scanner.nextLine());

                        System.out.print("Hora de saída (HH:MM): ");
                        LocalTime saida =
                                LocalTime.parse(scanner.nextLine());

                        portal.registrarPonto(
                                idPonto,
                                data,
                                entrada,
                                saida
                        );

                        System.out.println("Ponto registrado com sucesso!");

                    } catch (Exception e) {
                        System.out.println("Erro: " + e.getMessage());
                    }

                    break;

                case 3:

                    portal.listarFuncionarios();

                    break;

                case 4:

                    System.out.print("ID do funcionário: ");
                    int idBusca = scanner.nextInt();
                    scanner.nextLine();

                    Funcionario encontrado =
                            portal.buscarPorId(idBusca);

                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("Funcionário não encontrado.");
                    }

                    break;

                case 5:

                    System.out.print("ID do funcionário: ");
                    int idRemover = scanner.nextInt();
                    scanner.nextLine();

                    portal.removerFuncionario(idRemover);

                    System.out.println("Funcionário removido.");

                    break;

                case 6:

                    System.out.print("ID do funcionário: ");
                    int idRegistro = scanner.nextInt();
                    scanner.nextLine();

                    Funcionario func =
                            portal.buscarPorId(idRegistro);

                    if (func != null) {

                        if (func.getRegistros().isEmpty()) {
                            System.out.println(
                                    "Nenhum registro encontrado."
                            );
                        } else {

                            System.out.println(
                                    "Registros de "
                                            + func.getNome()
                            );

                            for (RegistroPonto r :
                                    func.getRegistros()) {

                                System.out.println(r);
                                System.out.println(
                                        "-------------------"
                                );
                            }
                        }

                    } else {
                        System.out.println(
                                "Funcionário não encontrado."
                        );
                    }

                    break;

                case 0:

                    System.out.println(
                            "Encerrando Portal RH..."
                    );

                    break;

                default:

                    System.out.println(
                            "Opção inválida."
                    );
            }

        } while (opcao != 0);

        scanner.close();
    }
}