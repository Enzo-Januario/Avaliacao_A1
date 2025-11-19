// Relatório Emergencial
public class RelatorioEmergencial extends Relatorio {
    private String tipoEmergencia;
    
    public RelatorioEmergencial(String tipoEmergencia) {
        super();
        this.titulo = "RELATÓRIO EMERGENCIAL";
        this.tipoEmergencia = tipoEmergencia;
        this.periodo = java.time.LocalDateTime.now().toString();
    }
    
    @Override
    protected void coletarDados() {
        conteudo.append("╔═══════════════════════════════════════════╗\n");
        conteudo.append("║   ALERTA DE EMERGÊNCIA               ║\n");
        conteudo.append("╚═══════════════════════════════════════════╝\n");
        conteudo.append("Tipo: ").append(tipoEmergencia).append("\n");
        conteudo.append("Momento: ").append(periodo).append("\n");
        conteudo.append("Fonte: Sistema de monitoramento em tempo real\n");
        conteudo.append("Prioridade: ALTA\n\n");
    }
    
    @Override
    protected void processarMetricas() {
        conteudo.append("╔═══════════════════════════════════════════╗\n");
        conteudo.append("║   DADOS CRÍTICOS IMEDIATOS               ║\n");
        conteudo.append("╚═══════════════════════════════════════════╝\n");
        conteudo.append("Status atual do sistema: DEGRADADO\n");
        conteudo.append("Veículos afetados: 8\n");
        conteudo.append("Entregas em risco: 34\n");
        conteudo.append("Equipes mobilizadas: 3\n");
        conteudo.append("Tempo estimado de resolução: 45 minutos\n");
        conteudo.append("Contatos acionados: Sim\n\n");
    }
    
    @Override
    protected void formatarRelatorio() {
    conteudo.append("╔═══════════════════════════════════════════╗\n");
    conteudo.append("║   AÇÕES REQUERIDAS                       ║\n");
    conteudo.append("╚═══════════════════════════════════════════╝\n");
    conteudo.append("Formato: Notificação urgente + SMS/Email\n");
    conteudo.append("Destinatário: Gerência + Equipe de Crise\n");
    conteudo.append("Requer: Resposta imediata\n");
    
    StringBuilder linha = new StringBuilder();
        for (int i = 0; i < 43; i++) {
        linha.append("━");
     }
    conteudo.append(linha.toString()).append("\n");
}
}