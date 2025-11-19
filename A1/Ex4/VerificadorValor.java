package Ex4;

// Verificador de Valor Suspeito
public class VerificadorValor extends VerificadorTransacao {
    private static final double VALOR_MAXIMO_PERMITIDO = 10000.0;
    private static final double VALOR_MINIMO_SUSPEITO = 0.01;
    
    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        System.out.println("Executando: " + getNomeVerificacao());
        
        if (transacao.getValor() <= 0) {
            return new ResultadoVerificacao(false, 
                "Valor invalido: " + transacao.getValor(), 
                getNomeVerificacao());
        }
        
        if (transacao.getValor() < VALOR_MINIMO_SUSPEITO) {
            return new ResultadoVerificacao(false, 
                "Valor muito baixo, potencialmente suspeito", 
                getNomeVerificacao());
        }
        
        if (transacao.getValor() > VALOR_MAXIMO_PERMITIDO) {
            return new ResultadoVerificacao(false, 
                "Valor excede o limite permitido de " + VALOR_MAXIMO_PERMITIDO, 
                getNomeVerificacao());
        }
        
        System.out.println("  Valor aprovado: " + transacao.getValor());
        return new ResultadoVerificacao(true, "Valor dentro dos limites", null);
    }
    
    @Override
    protected String getNomeVerificacao() {
        return "Verificacao de Valor";
    }
}
