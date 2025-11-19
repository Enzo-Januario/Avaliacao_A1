package Ex4;

// Classe que representa uma transacao
public class Transacao {
    private String id;
    private double valor;
    private String localizacao;
    private String usuarioId;
    private String dispositivo;
    private int tentativasRecentes;
    
    public Transacao(String id, double valor, String localizacao, 
                     String usuarioId, String dispositivo, int tentativasRecentes) {
        this.id = id;
        this.valor = valor;
        this.localizacao = localizacao;
        this.usuarioId = usuarioId;
        this.dispositivo = dispositivo;
        this.tentativasRecentes = tentativasRecentes;
    }
    
    public String getId() { return id; }
    public double getValor() { return valor; }
    public String getLocalizacao() { return localizacao; }
    public String getUsuarioId() { return usuarioId; }
    public String getDispositivo() { return dispositivo; }
    public int getTentativasRecentes() { return tentativasRecentes; }
}
