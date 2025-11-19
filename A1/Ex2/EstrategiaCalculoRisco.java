package Ex2;

// Interface Strategy - define o contrato para os algoritmos
public interface EstrategiaCalculoRisco {
    PerfilRisco calcularPerfil(Cliente cliente);
    String getNomeModelo();
}
