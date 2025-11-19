package Ex2;

// Context: classe que usa a estrategia
public class AnalisadorPerfil {
    private EstrategiaCalculoRisco estrategia;
    
    public AnalisadorPerfil(EstrategiaCalculoRisco estrategia) {
        this.estrategia = estrategia;
    }
    
    // Permite trocar a estrategia em tempo de execucao
    public void setEstrategia(EstrategiaCalculoRisco estrategia) {
        this.estrategia = estrategia;
    }
    
    public PerfilRisco analisar(Cliente cliente) {
        System.out.println("Analisando cliente: " + cliente.getNome());
        System.out.println("Utilizando: " + estrategia.getNomeModelo());
        System.out.println("----------------------------------------");
        
        return estrategia.calcularPerfil(cliente);
    }
}
