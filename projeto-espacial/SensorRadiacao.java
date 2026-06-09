import java.util.Random;

public class SensorRadiacao implements Sensor {
    public double lerValor() { return new Random().nextDouble() * 100; }
    public boolean verificarFuncionamento() { return true; }
    public String retornarTipo() { return "Radiacao"; }
}