public class ModuloAlertas implements Observer {
    
    @Override
    public void atualizar(String tipoSensor, double valor) {
        if (tipoSensor.equals("Temperatura") && valor > 30) {
            System.out.println("[ALERTA] Temperatura alta: " + valor + "°C");
        } else if (tipoSensor.equals("Umidade") && valor < 30) {
            System.out.println("[ALERTA] Umidade baixa: " + valor + "%");
        } else if (tipoSensor.equals("Poluição") && valor > 100) {
            System.out.println("[ALERTA] Nível de poluição crítico: " + valor);
        }
    }
}
