import java.util.ArrayList;
import java.util.List;

public class Funcionario {

    private int id;
    private String nome;
    private TipoFuncionario tipo;
    private List<RegistroPonto> registros;

    public Funcionario(int id,
                       String nome,
                       TipoFuncionario tipo) {

        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.registros = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public TipoFuncionario getTipo() {
        return tipo;
    }

    public String getNome() {
        return nome;
    }

    public List<RegistroPonto> getRegistros() {
        return registros;
    }

    public void adicionarRegistro(
            RegistroPonto registro) {

        registros.add(registro);
    }

    @Override
    public String toString() {
        return id + " - "
                + nome
                + " - "
                + tipo;
    }
}