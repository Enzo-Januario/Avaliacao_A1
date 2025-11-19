package Ex4;

// Classe principal para demonstracao
public class Main {
    
    public static void main(String[] args) {
        SistemaAntifraude sistema = new SistemaAntifraude();
        
        // Transacao valida
        Transacao t1 = new Transacao(
            "TXN001",
            5000.0,
            "Sao Paulo, Brasil",
            "USER001",
            "DEVICE001",
            1
        );
        sistema.processarTransacao(t1);
        
        // Transacao com valor suspeito
        Transacao t2 = new Transacao(
            "TXN002",
            15000.0,
            "Rio de Janeiro, Brasil",
            "USER003",
            "DEVICE002",
            2
        );
        sistema.processarTransacao(t2);
        
        // Transacao com localizacao bloqueada
        Transacao t3 = new Transacao(
            "TXN003",
            3000.0,
            "Pais Bloqueado",
            "USER001",
            "DEVICE001",
            1
        );
        sistema.processarTransacao(t3);
        
        // Transacao com historico suspeito
        Transacao t4 = new Transacao(
            "TXN004",
            2000.0,
            "Curitiba, Brasil",
            "USER002",
            "DEVICE003",
            2
        );
        sistema.processarTransacao(t4);
        
        // Transacao com dispositivo suspeito
        Transacao t5 = new Transacao(
            "TXN005",
            1500.0,
            "Brasilia, Brasil",
            "USER003",
            "Emulator-Android",
            1
        );
        sistema.processarTransacao(t5);
        
        // Demonstrando extensibilidade: adicionando nova verificacao
        System.out.println("\n========================================");
        System.out.println("Adicionando nova verificacao na cadeia");
        System.out.println("========================================\n");
        
        VerificadorHorario verificadorHorario = new VerificadorHorario();
        VerificadorValor verificadorValor = new VerificadorValor();
        VerificadorGeolocalizacao verificadorGeo = new VerificadorGeolocalizacao();
        VerificadorHistorico verificadorHistorico = new VerificadorHistorico();
        VerificadorDispositivo verificadorDispositivo = new VerificadorDispositivo();
        
        verificadorHorario.setProximo(verificadorValor);
        verificadorValor.setProximo(verificadorGeo);
        verificadorGeo.setProximo(verificadorHistorico);
        verificadorHistorico.setProximo(verificadorDispositivo);
        
        sistema.setCadeiaVerificacao(verificadorHorario);
        
        Transacao t6 = new Transacao(
            "TXN006",
            5000.0,
            "Sao Paulo, Brasil",
            "USER001",
            "DEVICE001",
            1
        );
        sistema.processarTransacao(t6);
    }
}
