package Ex2;

// Strategy Concreta: Modelo Agressivo
public class ModeloAgressivo implements EstrategiaCalculoRisco {
    
    @Override
    public PerfilRisco calcularPerfil(Cliente cliente) {
        // Formula agressiva: foca em potencial de ganho e horizonte longo
        double pontuacao = 0.0;
        
        // Peso maior para idade jovem (40% do score)
        if (cliente.getIdade() < 30) {
            pontuacao += 40.0;
        } else if (cliente.getIdade() < 40) {
            pontuacao += 30.0;
        } else if (cliente.getIdade() < 50) {
            pontuacao += 20.0;
        } else {
            pontuacao += 10.0;
        }
        
        // Horizonte de investimento (30% do score)
        if (cliente.getAnosInvestimento() >= 15) {
            pontuacao += 30.0;
        } else if (cliente.getAnosInvestimento() >= 10) {
            pontuacao += 20.0;
        } else if (cliente.getAnosInvestimento() >= 5) {
            pontuacao += 10.0;
        }
        
        // Tolerancia a perda (30% do score)
        pontuacao += (cliente.getToleranciaPerda() / 100.0) * 30.0;
        
        String classificacao = determinarClassificacao(pontuacao);
        String recomendacao = gerarRecomendacao(pontuacao);
        String justificativa = "Modelo agressivo prioriza crescimento de longo prazo, "
                             + "com maior exposicao a ativos de renda variavel.";
        
        return new PerfilRisco(classificacao, pontuacao, recomendacao, justificativa);
    }
    
    private String determinarClassificacao(double pontuacao) {
        if (pontuacao >= 80) return "MUITO AGRESSIVO";
        if (pontuacao >= 60) return "AGRESSIVO";
        if (pontuacao >= 40) return "MODERADO AGRESSIVO";
        if (pontuacao >= 20) return "MODERADO";
        return "CONSERVADOR";
    }
    
    private String gerarRecomendacao(double pontuacao) {
        if (pontuacao >= 80) {
            return "100% Renda Variavel (Acoes, FIIs, Criptomoedas)";
        } else if (pontuacao >= 60) {
            return "80% Renda Variavel, 20% Renda Fixa";
        } else if (pontuacao >= 40) {
            return "60% Renda Variavel, 40% Renda Fixa";
        } else if (pontuacao >= 20) {
            return "40% Renda Variavel, 60% Renda Fixa";
        }
        return "20% Renda Variavel, 80% Renda Fixa";
    }
    
    @Override
    public String getNomeModelo() {
        return "Modelo Agressivo";
    }
}