// Factory concreta para Relatório Emergencial
public class RelatorioEmergencialFactory extends RelatorioFactory {
    private String tipoEmergencia;
    
    public RelatorioEmergencialFactory(String tipoEmergencia) {
        this.tipoEmergencia = tipoEmergencia;
    }
    
    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioEmergencial(tipoEmergencia);
    }
}