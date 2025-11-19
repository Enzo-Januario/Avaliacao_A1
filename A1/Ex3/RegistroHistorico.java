import java.util.ArrayList;
import java.util.List;

public class RegistroHistorico implements Observer {
    private List<String> historico;

    public RegistroHistorico() {
        this.historico = new ArrayList<>();
    }

    @Override
    public void atualizar(String tipoSensor, double valor) {
        String registro = tipoSensor + ": " + valor;
        historico.add(registro);
        System.out.println("[REGISTRO HISTÓRICO] Salvo: " + registro);
    }

    public void exibirHistorico() {
        System.out.println("\n=== HISTÓRICO ===");
        for (String registro : historico) {
            System.out.println(registro);
        }
    }
}
