public class ModuloVida extends ComponenteEspacial {
    public ModuloVida(int id, String nome) {
        super(id, nome);
    }

    @Override
    public void monitorar() {
        System.out.println("Modulo funcionando normalmente.");
    }
}