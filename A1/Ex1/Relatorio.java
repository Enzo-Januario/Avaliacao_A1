// Classe base abstrata para relatórios
public abstract class Relatorio {
    protected String titulo;
    protected String periodo;
    protected StringBuilder conteudo;
    
    public Relatorio() {
        this.conteudo = new StringBuilder();
    }
    
    public final String gerar() {
        coletarDados();
        processarMetricas();
        formatarRelatorio();
        return conteudo.toString();
    }
    
    protected abstract void coletarDados();
    protected abstract void processarMetricas();
    protected abstract void formatarRelatorio();
    
    public String getTitulo() {
        return titulo;
    }
}