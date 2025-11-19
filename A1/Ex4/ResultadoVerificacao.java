package Ex4;

// Classe que representa o resultado da verificacao
public class ResultadoVerificacao {
    private boolean aprovado;
    private String mensagem;
    private String etapaFalha;
    
    public ResultadoVerificacao(boolean aprovado, String mensagem, String etapaFalha) {
        this.aprovado = aprovado;
        this.mensagem = mensagem;
        this.etapaFalha = etapaFalha;
    }
    
    public boolean isAprovado() { return aprovado; }
    public String getMensagem() { return mensagem; }
    public String getEtapaFalha() { return etapaFalha; }
}
