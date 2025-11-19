package Ex2;

// Classe que representa os dados do cliente
public class Cliente {
    private String nome;
    private int idade;
    private double rendaMensal;
    private double patrimonioAtual;
    private int anosInvestimento;
    private double toleranciaPerda; // Percentual (0-100)
    
    public Cliente(String nome, int idade, double rendaMensal, 
                   double patrimonioAtual, int anosInvestimento, 
                   double toleranciaPerda) {
        this.nome = nome;
        this.idade = idade;
        this.rendaMensal = rendaMensal;
        this.patrimonioAtual = patrimonioAtual;
        this.anosInvestimento = anosInvestimento;
        this.toleranciaPerda = toleranciaPerda;
    }
    
    // Getters
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public double getRendaMensal() { return rendaMensal; }
    public double getPatrimonioAtual() { return patrimonioAtual; }
    public int getAnosInvestimento() { return anosInvestimento; }
    public double getToleranciaPerda() { return toleranciaPerda; }
}
