// Factory concreta para Relatório Diário
public class RelatorioDiarioFactory extends RelatorioFactory {
    
    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}