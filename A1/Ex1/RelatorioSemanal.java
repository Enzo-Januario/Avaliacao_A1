// Relatório Semanal
public class RelatorioSemanal extends Relatorio {
    
    public RelatorioSemanal() {
        super();
        this.titulo = "Relatório Operacional Semanal";
        this.periodo = "Semana " + java.time.temporal.WeekFields.ISO.weekOfYear()
                       .getFrom(java.time.LocalDate.now());
    }
    
    @Override
    protected void coletarDados() {
        conteudo.append("╔══════════════════════════════════════╗\n");
        conteudo.append("║   COLETA DE DADOS SEMANAIS          ║\n");
        conteudo.append("╚══════════════════════════════════════╝\n");
        conteudo.append("Fonte: Data Warehouse + Analytics\n");
        conteudo.append("Período: ").append(periodo).append("\n");
        conteudo.append("Agregação: Médias e totalizações semanais\n\n");
    }
    
    @Override
    protected void processarMetricas() {
        conteudo.append("╔══════════════════════════════════════╗\n");
        conteudo.append("║   ANÁLISE CONSOLIDADA               ║\n");
        conteudo.append("╚══════════════════════════════════════╝\n");
        conteudo.append("Total de entregas: 1.543\n");
        conteudo.append("Crescimento vs semana anterior: +12%\n");
        conteudo.append("Taxa de satisfação: 96.8%\n");
        conteudo.append("Receita gerada: R$ 87.450,00\n");
        conteudo.append("Quilometragem total: 12.847 km\n");
        conteudo.append("Incidentes críticos: 2\n\n");
    }
    
    @Override
    protected void formatarRelatorio() {
        conteudo.append("╔══════════════════════════════════════╗\n");
        conteudo.append("║   ESPECIFICAÇÕES DO RELATÓRIO       ║\n");
        conteudo.append("╚══════════════════════════════════════╝\n");
        conteudo.append("Formato: Estruturado com gráficos (texto)\n");
        conteudo.append("Destinatário: Diretoria e Stakeholders\n");
        conteudo.append("Inclui: Comparativos e tendências\n");
        conteudo.append("Gerado em: ").append(java.time.LocalDateTime.now()).append("\n");
    }
}