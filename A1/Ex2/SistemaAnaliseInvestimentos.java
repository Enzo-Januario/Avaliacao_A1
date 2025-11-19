package Ex2;

// Sistema principal demonstrando o uso
public class SistemaAnaliseInvestimentos {
    
    public static void main(String[] args) {
        System.out.println("SISTEMA DE ANALISE DE PERFIL DE RISCO");
        System.out.println("========================================\n");
        
        // Criando clientes com perfis diferentes
        Cliente cliente1 = new Cliente(
            "João Silva", 
            28, 
            8000.0, 
            50000.0, 
            20, 
            80.0
        );
        
        Cliente cliente2 = new Cliente(
            "Maria Santos", 
            55, 
            15000.0, 
            800000.0, 
            5, 
            30.0
        );
        
        Cliente cliente3 = new Cliente(
            "Pedro Costa", 
            42, 
            10000.0, 
            200000.0, 
            10, 
            50.0
        );
        
        // Criando o analisador com modelo agressivo
        AnalisadorPerfil analisador = new AnalisadorPerfil(new ModeloAgressivo());
        
        // Analisando cliente 1 com modelo agressivo
        PerfilRisco perfil1 = analisador.analisar(cliente1);
        System.out.println(perfil1);
        System.out.println("\n========================================\n");
        
        // Trocando para modelo conservador dinamicamente
        analisador.setEstrategia(new ModeloConservador());
        
        // Analisando cliente 2 com modelo conservador
        PerfilRisco perfil2 = analisador.analisar(cliente2);
        System.out.println(perfil2);
        System.out.println("\n========================================\n");
        
        // Trocando para modelo moderado
        analisador.setEstrategia(new ModeloModerado());
        
        // Analisando cliente 3 com modelo moderado
        PerfilRisco perfil3 = analisador.analisar(cliente3);
        System.out.println(perfil3);
        System.out.println("\n========================================\n");
        
        // Demonstrando flexibilidade: mesmo cliente, diferentes modelos
        System.out.println("COMPARACAO: Mesmo cliente, modelos diferentes");
        System.out.println("========================================\n");
        
        analisador.setEstrategia(new ModeloAgressivo());
        PerfilRisco perfilAgressivo = analisador.analisar(cliente3);
        System.out.println(perfilAgressivo);
        System.out.println("\n");
        
        analisador.setEstrategia(new ModeloConservador());
        PerfilRisco perfilConservador = analisador.analisar(cliente3);
        System.out.println(perfilConservador);
    }
}
