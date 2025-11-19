package Ex5;

public class Main {
    public static void main(String[] args) {
        LogManager logger = LogManager.getInstance();
        
        logger.registrarErro("Falha na conexao com banco de dados");
        logger.registrarEvento("Usuario realizou login");
        logger.registrarAuditoria("Alteracao de permissoes do usuario admin");
        
        // Verifica que sempre retorna a mesma instancia
        LogManager logger2 = LogManager.getInstance();
        System.out.println("\nMesma instancia: " + (logger == logger2));
    }
}
