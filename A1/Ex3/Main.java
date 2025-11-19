public class Main {
    public static void main(String[] args) {
        // Criar sensores
        Sensor sensorTemperatura = new Sensor("Temperatura");
        Sensor sensorUmidade = new Sensor("Umidade");
        Sensor sensorPoluicao = new Sensor("Poluição");

        // Criar módulos observadores
        PainelControle painel = new PainelControle();
        ModuloAlertas alertas = new ModuloAlertas();
        RegistroHistorico registro = new RegistroHistorico();

        // Registrar observadores nos sensores
        sensorTemperatura.adicionarObserver(painel);
        sensorTemperatura.adicionarObserver(alertas);
        sensorTemperatura.adicionarObserver(registro);

        sensorUmidade.adicionarObserver(painel);
        sensorUmidade.adicionarObserver(alertas);
        sensorUmidade.adicionarObserver(registro);

        sensorPoluicao.adicionarObserver(painel);
        sensorPoluicao.adicionarObserver(alertas);
        sensorPoluicao.adicionarObserver(registro);

        // Simular atualizações dos sensores
        System.out.println("=== ATUALIZAÇÕES DOS SENSORES ===\n");
        
        sensorTemperatura.atualizarValor(25.5);
        System.out.println();
        
        sensorUmidade.atualizarValor(60.0);
        System.out.println();
        
        sensorTemperatura.atualizarValor(35.0); // Deve gerar alerta
        System.out.println();
        
        sensorUmidade.atualizarValor(25.0); // Deve gerar alerta
        System.out.println();
        
        sensorPoluicao.atualizarValor(120.0); // Deve gerar alerta
        System.out.println();

        // Exibir histórico
        registro.exibirHistorico();
    }
}
