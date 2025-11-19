package Ex2;

// Classe que representa o resultado da análise
public class PerfilRisco {
    private String classificacao;
    private double pontuacao;
    private String recomendacao;
    private String justificativa;
    
    public PerfilRisco(String classificacao, double pontuacao, 
                       String recomendacao, String justificativa) {
        this.classificacao = classificacao;
        this.pontuacao = pontuacao;
        this.recomendacao = recomendacao;
        this.justificativa = justificativa;
    }
    
    public String getClassificacao() { return classificacao; }
    public double getPontuacao() { return pontuacao; }
    public String getRecomendacao() { return recomendacao; }
    public String getJustificativa() { return justificativa; }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Classificacao: ").append(classificacao).append("\n");
        sb.append("Pontuacao: ").append(String.format("%.2f", pontuacao)).append("\n");
        sb.append("Recomendacao: ").append(recomendacao).append("\n");
        sb.append("Justificativa: ").append(justificativa);
        return sb.toString();
    }
}