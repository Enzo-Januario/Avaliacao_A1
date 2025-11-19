package Ex4;

import java.util.List;
import java.util.Arrays;

// Verificador de Dispositivo
public class VerificadorDispositivo extends VerificadorTransacao {
    private List<String> dispositivosConhecidos;
    
    public VerificadorDispositivo() {
        this.dispositivosConhecidos = Arrays.asList(
            "DEVICE001", "DEVICE002", "DEVICE003"
        );
    }
    
    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        System.out.println("Executando: " + getNomeVerificacao());
        
        if (transacao.getDispositivo().contains("Emulator")) {
            return new ResultadoVerificacao(false, 
                "Dispositivo emulado detectado", 
                getNomeVerificacao());
        }
        
        if (!dispositivosConhecidos.contains(transacao.getDispositivo()) && 
            !transacao.getDispositivo().startsWith("DEVICE")) {
            return new ResultadoVerificacao(false, 
                "Dispositivo desconhecido: " + transacao.getDispositivo(), 
                getNomeVerificacao());
        }
        
        System.out.println("  Dispositivo aprovado: " + transacao.getDispositivo());
        return new ResultadoVerificacao(true, "Dispositivo valido", null);
    }
    
    @Override
    protected String getNomeVerificacao() {
        return "Verificacao de Dispositivo";
    }
}
