import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class PortalRH {

    private List<Funcionario> funcionarios =
            new ArrayList<>();

    public void adicionarFuncionario(
            Funcionario funcionario) {

        funcionarios.add(funcionario);
    }

    public Funcionario buscarPorId(int id) {

        for (Funcionario funcionario : funcionarios) {

            if (funcionario.getId() == id) {
                return funcionario;
            }
        }

        return null;
    }

    public void removerFuncionario(int id) {

        Funcionario funcionario = buscarPorId(id);

        if (funcionario != null) {
            funcionarios.remove(funcionario);
        }
    }

    public void listarFuncionarios() {

        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario);
        }
    }

    public void registrarPonto(
            int id,
            LocalDate data,
            LocalTime entrada,
            LocalTime saida)
            throws RegistroInvalidoException {

        Funcionario funcionario =
                buscarPorId(id);

        if (funcionario == null) {
            throw new RegistroInvalidoException(
                    "Funcionário não encontrado.");
        }

        if (funcionario.getTipo()
                == TipoFuncionario.GERENTE
                || funcionario.getTipo()
                == TipoFuncionario.ESTAGIARIO) {

            throw new RegistroInvalidoException(
                    "Este tipo de funcionário não bate ponto.");
        }

        if (!entrada.isAfter(LocalTime.of(5, 59))) {

            throw new RegistroInvalidoException(
                    "Entrada antes das 06:00.");
        }

        if (saida.isAfter(LocalTime.of(22, 0))) {

            throw new RegistroInvalidoException(
                    "Saída após as 22:00.");
        }

        if (!saida.isAfter(entrada)) {

            throw new RegistroInvalidoException(
                    "Horário de saída inválido.");
        }

        long horas =
                Duration.between(
                        entrada,
                        saida
                ).toHours() - 1;

        switch (funcionario.getTipo()) {

            case ANALISTA:
            case ASSISTENTE:

                if (horas > 11) {
                    throw new RegistroInvalidoException(
                            "Limite de 3 horas extras excedido."
                    );
                }
                break;

            case COORDENADOR:

                if (horas > 13) {
                    throw new RegistroInvalidoException(
                            "Limite de 5 horas extras excedido."
                    );
                }
                break;
        }

        funcionario.adicionarRegistro(
                new RegistroPonto(
                        data,
                        entrada,
                        saida
                )
        );
    }
}