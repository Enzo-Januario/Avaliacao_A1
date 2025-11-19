package Ex4;

import java.util.Map;
import java.util.HashMap;

// Verificador de Historico do Usuario
public class VerificadorHistorico extends VerificadorTransacao {
    private Map<String, Integer> historicoUsuarios;
    private static final int MAX_TENTATIVAS_PERMITIDAS = 5;
    
    public VerificadorHistorico() {
        this.historicoUsuarios = new HashMap<>();
        historicoUsuarios.put("USER001", 2);
        historicoUsuarios.put("USER002", 8);
        historicoUsuarios.put("USER003", 1);
    }
    
    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        System.out.println("Executando: " + getNomeVerificacao());
        
        Integer tentativasAnteriores = historicoUsuarios.get(transacao.getUsuarioId());
        
        if (tentativasAnteriores != null && tentativasAnteriores > MAX_TENTATIVAS_PERMITIDAS) {
            return new ResultadoVerificacao(false, 
                "Usuario com historico suspeito: " + tentativasAnteriores + " tentativas anteriores", 
                getNomeVerificacao());
        }
        
        if (transacao.getTentativasRecentes() > 3) {
            return new ResultadoVerificacao(false, 
                "Multiplas tentativas recentes detectadas: " + transacao.getTentativasRecentes(), 
                getNomeVerificacao());
        }
        
        System.out.println("  Historico do usuario aprovado");
        return new ResultadoVerificacao(true, "Historico do usuario valido", null);
    }
    
    @Override
    protected String getNomeVerificacao() {
        return "Verificacao de Historico";
    }
}
