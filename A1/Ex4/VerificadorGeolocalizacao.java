package Ex4;

import java.util.List;
import java.util.Arrays;

// Verificador de Geolocalizacao
public class VerificadorGeolocalizacao extends VerificadorTransacao {
    private List<String> locaisProibidos;
    
    public VerificadorGeolocalizacao() {
        this.locaisProibidos = Arrays.asList("Pais Bloqueado", "Regiao Restrita");
    }
    
    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        System.out.println("Executando: " + getNomeVerificacao());
        
        for (String localProibido : locaisProibidos) {
            if (transacao.getLocalizacao().contains(localProibido)) {
                return new ResultadoVerificacao(false, 
                    "Localizacao bloqueada: " + transacao.getLocalizacao(), 
                    getNomeVerificacao());
            }
        }
        
        System.out.println("  Localizacao aprovada: " + transacao.getLocalizacao());
        return new ResultadoVerificacao(true, "Localizacao valida", null);
    }
    
    @Override
    protected String getNomeVerificacao() {
        return "Verificacao de Geolocalizacao";
    }
}
