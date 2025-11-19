package Ex4;

// Nova verificacao que pode ser adicionada sem modificar as existentes
public class VerificadorHorario extends VerificadorTransacao {
    
    @Override
    protected ResultadoVerificacao executarVerificacao(Transacao transacao) {
        System.out.println("Executando: " + getNomeVerificacao());
        
        int hora = java.time.LocalTime.now().getHour();
        
        if (hora >= 2 && hora <= 5) {
            return new ResultadoVerificacao(false, 
                "Transacao em horario suspeito: " + hora + "h", 
                getNomeVerificacao());
        }
        
        System.out.println("  Horario aprovado: " + hora + "h");
        return new ResultadoVerificacao(true, "Horario normal de operacao", null);
    }
    
    @Override
    protected String getNomeVerificacao() {
        return "Verificacao de Horario";
    }
}
