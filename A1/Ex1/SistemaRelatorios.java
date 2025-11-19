// Sistema principal - VERSÃO CORRIGIDA
public class SistemaRelatorios {
    
    // Método auxiliar para repetir strings (compatível com Java 8+)
    private static String repetir(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    public static void main(String[] args) {
        System.out.println("SISTEMA DE RELATÓRIOS LOGÍSTICOS\n");
        
        // Gerando relatório diário
        RelatorioFactory factoryDiario = new RelatorioDiarioFactory();
        String relatorioDiario = factoryDiario.gerarRelatorio();
        System.out.println(relatorioDiario);
        System.out.println("\n" + repetir("=", 50) + "\n");
        
        // Gerando relatório semanal
        RelatorioFactory factorySemanal = new RelatorioSemanalFactory();
        String relatorioSemanal = factorySemanal.gerarRelatorio();
        System.out.println(relatorioSemanal);
        System.out.println("\n" + repetir("=", 50) + "\n");
        
        // Gerando relatório emergencial
        RelatorioFactory factoryEmergencial = 
            new RelatorioEmergencialFactory("Acidente em rota principal");
        String relatorioEmergencial = factoryEmergencial.gerarRelatorio();
        System.out.println(relatorioEmergencial);
        System.out.println("\n" + repetir("=", 50) + "\n");
        
        // Demonstrando extensibilidade
        System.out.println("Sistema permite adicionar novos tipos de relatórios");
        System.out.println("   sem modificar as classes existentes!");
    }
}