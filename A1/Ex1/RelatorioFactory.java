// Factory abstrata - VERSÃO CORRIGIDA
public abstract class RelatorioFactory {
    
    // Método auxiliar para repetir strings
    protected String repetir(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    // Factory Method
    public abstract Relatorio criarRelatorio();
    
    // Método público que usa o factory method
    public String gerarRelatorio() {
        Relatorio relatorio = criarRelatorio();
        System.out.println("Gerando: " + relatorio.getTitulo());
        System.out.println(repetir("━", 50));
        return relatorio.gerar();
    }
}