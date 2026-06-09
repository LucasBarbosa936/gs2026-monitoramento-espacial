import java.util.Random;

public class SensorTemperatura implements Sensor {
    public double lerValor() { return new Random().nextDouble() * 120; }
    public boolean verificarFuncionamento() { return true; }
    public String retornarTipo() { return "Temperatura"; }
}