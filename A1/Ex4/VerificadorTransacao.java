package Ex4;

// Classe abstrata base para as verificacoes
public abstract class VerificadorTransacao {
    protected VerificadorTransacao proximoVerificador;
    
    public void setProximo(VerificadorTransacao proximo) {
        this.proximoVerificador = proximo;
    }
    
    public ResultadoVerificacao verificar(Transacao transacao) {
        ResultadoVerificacao resultado = executarVerificacao(transacao);
        
        if (!resultado.isAprovado()) {
            return resultado;
        }
        
        if (proximoVerificador != null) {
            return proximoVerificador.verificar(transacao);
        }
        
        return new ResultadoVerificacao(true, "Transacao aprovada em todas as verificacoes", null);
    }
    
    protected abstract ResultadoVerificacao executarVerificacao(Transacao transacao);
    protected abstract String getNomeVerificacao();
}
