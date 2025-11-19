package Ex4;

// Sistema Antifraude que monta a cadeia
public class SistemaAntifraude {
    private VerificadorTransacao cadeiaVerificacao;
    
    public SistemaAntifraude() {
        construirCadeiaVerificacao();
    }
    
    private void construirCadeiaVerificacao() {
        VerificadorValor verificadorValor = new VerificadorValor();
        VerificadorGeolocalizacao verificadorGeo = new VerificadorGeolocalizacao();
        VerificadorHistorico verificadorHistorico = new VerificadorHistorico();
        VerificadorDispositivo verificadorDispositivo = new VerificadorDispositivo();
        
        verificadorValor.setProximo(verificadorGeo);
        verificadorGeo.setProximo(verificadorHistorico);
        verificadorHistorico.setProximo(verificadorDispositivo);
        
        this.cadeiaVerificacao = verificadorValor;
    }
    
    public ResultadoVerificacao processarTransacao(Transacao transacao) {
        System.out.println("\n========================================");
        System.out.println("Processando transacao: " + transacao.getId());
        System.out.println("========================================");
        
        ResultadoVerificacao resultado = cadeiaVerificacao.verificar(transacao);
        
        System.out.println("\n--- Resultado ---");
        if (resultado.isAprovado()) {
            System.out.println("STATUS: APROVADO");
            System.out.println("Mensagem: " + resultado.getMensagem());
        } else {
            System.out.println("STATUS: REPROVADO");
            System.out.println("Etapa: " + resultado.getEtapaFalha());
            System.out.println("Motivo: " + resultado.getMensagem());
        }
        System.out.println("========================================\n");
        
        return resultado;
    }
    
    public void setCadeiaVerificacao(VerificadorTransacao cadeia) {
        this.cadeiaVerificacao = cadeia;
    }
}