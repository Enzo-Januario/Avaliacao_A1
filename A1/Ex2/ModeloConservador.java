package Ex2;

// Strategy Concreta: Modelo Conservador
public class ModeloConservador implements EstrategiaCalculoRisco {
    
    @Override
    public PerfilRisco calcularPerfil(Cliente cliente) {
        // Formula conservadora: prioriza preservacao de capital
        double pontuacao = 0.0;
        
        // Idade com peso invertido (20% do score)
        if (cliente.getIdade() >= 60) {
            pontuacao += 5.0;
        } else if (cliente.getIdade() >= 50) {
            pontuacao += 10.0;
        } else if (cliente.getIdade() >= 40) {
            pontuacao += 15.0;
        } else {
            pontuacao += 20.0;
        }
        
        // Patrimonio como colchao de seguranca (30% do score)
        if (cliente.getPatrimonioAtual() >= 500000) {
            pontuacao += 30.0;
        } else if (cliente.getPatrimonioAtual() >= 200000) {
            pontuacao += 25.0;
        } else if (cliente.getPatrimonioAtual() >= 100000) {
            pontuacao += 20.0;
        } else if (cliente.getPatrimonioAtual() >= 50000) {
            pontuacao += 15.0;
        } else {
            pontuacao += 10.0;
        }
        
        // Horizonte curto/medio (20% do score)
        if (cliente.getAnosInvestimento() <= 3) {
            pontuacao += 5.0;
        } else if (cliente.getAnosInvestimento() <= 7) {
            pontuacao += 10.0;
        } else if (cliente.getAnosInvestimento() <= 12) {
            pontuacao += 15.0;
        } else {
            pontuacao += 20.0;
        }
        
        // Tolerancia com peso menor (30% do score)
        pontuacao += (cliente.getToleranciaPerda() / 100.0) * 30.0;
        
        String classificacao = determinarClassificacao(pontuacao);
        String recomendacao = gerarRecomendacao(pontuacao);
        String justificativa = "Modelo conservador foca na preservacao de capital e "
                             + "previsibilidade de retornos, com minima exposicao a volatilidade.";
        
        return new PerfilRisco(classificacao, pontuacao, recomendacao, justificativa);
    }
    
    private String determinarClassificacao(double pontuacao) {
        if (pontuacao >= 75) return "MODERADO";
        if (pontuacao >= 55) return "MODERADO CONSERVADOR";
        if (pontuacao >= 35) return "CONSERVADOR";
        if (pontuacao >= 15) return "MUITO CONSERVADOR";
        return "ULTRA CONSERVADOR";
    }
    
    private String gerarRecomendacao(double pontuacao) {
        if (pontuacao >= 75) {
            return "40% Renda Variavel, 60% Renda Fixa";
        } else if (pontuacao >= 55) {
            return "25% Renda Variavel, 75% Renda Fixa";
        } else if (pontuacao >= 35) {
            return "10% Renda Variavel, 90% Renda Fixa";
        } else if (pontuacao >= 15) {
            return "100% Renda Fixa (Titulos Publicos e CDBs)";
        }
        return "100% Renda Fixa Conservadora (Tesouro Selic)";
    }
    
    @Override
    public String getNomeModelo() {
        return "Modelo Conservador";
    }
}
