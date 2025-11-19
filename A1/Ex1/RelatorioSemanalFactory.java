// Factory concreta para Relatório Semanal
public class RelatorioSemanalFactory extends RelatorioFactory {
    
    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioSemanal();
    }
}