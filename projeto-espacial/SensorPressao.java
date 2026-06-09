import java.util.Random;

public class SensorPressao implements Sensor {
    public double lerValor() { return 50 + new Random().nextDouble() * 200; }
    public boolean verificarFuncionamento() { return true; }
    public String retornarTipo() { return "Pressao"; }
}