public abstract class SistemaPropulsao {
    protected boolean ligado;
    protected int potencia;

    public void ligar() { ligado = true; }
    public void desligar() { ligado = false; }

    public abstract double calcularEmpuxo();
    public abstract void acelerar(int potencia);
}