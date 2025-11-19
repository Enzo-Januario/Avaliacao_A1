// Relatório Diário
public class RelatorioDiario extends Relatorio {
    
    public RelatorioDiario() {
        super();
        this.titulo = "Relatório Operacional Diário";
        this.periodo = java.time.LocalDate.now().toString();
    }
    
    @Override
    protected void coletarDados() {
        conteudo.append("=== COLETA DE DADOS DIÁRIOS ===\n");
        conteudo.append("Fonte: Banco de dados operacional em tempo real\n");
        conteudo.append("Período: ").append(periodo).append("\n\n");
    }
    
    @Override
    protected void processarMetricas() {
        conteudo.append("=== MÉTRICAS PRIORIZADAS ===\n");
        conteudo.append("• Entregas realizadas: 247\n");
        conteudo.append("• Taxa de sucesso: 98.5%\n");
        conteudo.append("• Tempo médio de entrega: 2h 15min\n");
        conteudo.append("• Veículos em operação: 45\n");
        conteudo.append("• Ocorrências reportadas: 3\n\n");
    }
    
    @Override
    protected void formatarRelatorio() {
        conteudo.append("=== FORMATO ===\n");
        conteudo.append("Tipo: Texto simples para visualização rápida\n");
        conteudo.append("Destinatário: Gerentes operacionais\n");
        conteudo.append("Gerado em: ").append(java.time.LocalDateTime.now()).append("\n");
    }
}