package Ex5;

public class LogManager {
    private static volatile LogManager instance;
    private static final Object lock = new Object();
    
    private LogManager() {
        if (instance != null) {
            throw new IllegalStateException("Instancia ja existe");
        }
    }
    
    public static LogManager getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new LogManager();
                }
            }
        }
        return instance;
    }
    
    public void registrarErro(String mensagem) {
        String log = "[ERRO] " + mensagem;
        escreverEmArquivo(log);
        enviarParaServidor(log);
    }
    
    public void registrarEvento(String mensagem) {
        String log = "[EVENTO] " + mensagem;
        escreverEmArquivo(log);
        enviarParaServidor(log);
    }
    
    public void registrarAuditoria(String mensagem) {
        String log = "[AUDITORIA] " + mensagem;
        escreverEmArquivo(log);
        enviarParaServidor(log);
    }
    
    private void escreverEmArquivo(String log) {
        System.out.println("Arquivo: " + log);
    }
    
    private void enviarParaServidor(String log) {
        System.out.println("Servidor: " + log);
    }
}