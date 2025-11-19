package Ex2;

// Strategy Concreta: Modelo Moderado
public class ModeloModerado implements EstrategiaCalculoRisco {
    
    @Override
    public PerfilRisco calcularPerfil(Cliente cliente) {
        // Formula moderada: equilibrio entre seguranca e crescimento
        double pontuacao = 0.0;
        
        // Idade com pesos equilibrados (25% do score)
        if (cliente.getIdade() < 35) {
            pontuacao += 25.0;
        } else if (cliente.getIdade() < 50) {
            pontuacao += 20.0;
        } else if (cliente.getIdade() < 60) {
            pontuacao += 15.0;
        } else {
            pontuacao += 10.0;
        }
        
        // Renda mensal e patrimonio (25% do score)
        double proporcaoPatrimonio = cliente.getPatrimonioAtual() / 
                                    (cliente.getRendaMensal() * 12);
        if (proporcaoPatrimonio >= 5.0) {
            pontuacao += 25.0;
        } else if (proporcaoPatrimonio >= 3.0) {
            pontuacao += 20.0;
        } else if (proporcaoPatrimonio >= 1.0) {
            pontuacao += 15.0;
        } else {
            pontuacao += 10.0;
        }
        
        // Horizonte de investimento (25% do score)
        if (cliente.getAnosInvestimento() >= 10) {
            pontuacao += 25.0;
        } else if (cliente.getAnosInvestimento() >= 5) {
            pontuacao += 20.0;
        } else {
            pontuacao += 15.0;
        }
        
        // Tolerancia a perda (25% do score)
        pontuacao += (cliente.getToleranciaPerda() / 100.0) * 25.0;
        
        String classificacao = determinarClassificacao(pontuacao);
        String recomendacao = gerarRecomendacao(pontuacao);
        String justificativa = "Modelo moderado busca equilibrio entre protecao de capital "
                             + "e oportunidades de crescimento, distribuindo riscos.";
        
        return new PerfilRisco(classificacao, pontuacao, recomendacao, justificativa);
    }
    
    private String determinarClassificacao(double pontuacao) {
        if (pontuacao >= 85) return "AGRESSIVO";
        if (pontuacao >= 65) return "MODERADO AGRESSIVO";
        if (pontuacao >= 45) return "MODERADO";
        if (pontuacao >= 25) return "MODERADO CONSERVADOR";
        return "CONSERVADOR";
    }
    
    private String gerarRecomendacao(double pontuacao) {
        if (pontuacao >= 85) {
            return "70% Renda Variavel, 30% Renda Fixa";
        } else if (pontuacao >= 65) {
            return "60% Renda Variavel, 40% Renda Fixa";
        } else if (pontuacao >= 45) {
            return "50% Renda Variavel, 50% Renda Fixa";
        } else if (pontuacao >= 25) {
            return "30% Renda Variavel, 70% Renda Fixa";
        }
        return "15% Renda Variavel, 85% Renda Fixa";
    }
    
    @Override
    public String getNomeModelo() {
        return "Modelo Moderado";
    }
}
