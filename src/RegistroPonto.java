import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class RegistroPonto {

    private LocalDate data;
    private LocalTime entrada;
    private LocalTime saida;
    private long horasTrabalhadas;

    public RegistroPonto(LocalDate data,
                         LocalTime entrada,
                         LocalTime saida) {

        this.data = data;
        this.entrada = entrada;
        this.saida = saida;

        calcularHoras();
    }

    private void calcularHoras() {

        long minutos =
                Duration.between(entrada, saida).toMinutes();

        minutos -= 60;

        horasTrabalhadas = minutos / 60;
    }

    public long getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    @Override
    public String toString() {
        return "Data: " + data +
                "\nEntrada: " + entrada +
                "\nSaída: " + saida +
                "\nHoras Trabalhadas: " + horasTrabalhadas;
    }
}