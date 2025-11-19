public class PainelControle implements Observer {
    
    @Override
    public void atualizar(String tipoSensor, double valor) {
        System.out.println("[PAINEL DE CONTROLE] " + tipoSensor + ": " + valor);
    }
}
