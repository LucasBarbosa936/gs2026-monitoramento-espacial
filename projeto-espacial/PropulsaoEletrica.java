public class PropulsaoEletrica extends SistemaPropulsao {
    public void acelerar(int potencia) { this.potencia = potencia; }
    public double calcularEmpuxo() { return potencia * 25; }
}