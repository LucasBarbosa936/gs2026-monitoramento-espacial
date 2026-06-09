public class DadosMissao {
    private String coordenadas;
    private double combustivel;
    private String trajetoria;
    private int tripulantes;
    private final String senha = "SPACE2026";

    public DadosMissao(String coordenadas, double combustivel, String trajetoria, int tripulantes) {
        this.coordenadas = coordenadas;
        setCombustivel(combustivel);
        this.trajetoria = trajetoria;
        this.tripulantes = tripulantes;
    }

    public String getCoordenadas(String senhaInformada) {
        return senha.equals(senhaInformada) ? coordenadas : "Acesso negado";
    }

    public void setCombustivel(double combustivel) {
        if (combustivel >= 0 && combustivel <= 100) {
            this.combustivel = combustivel;
        }
    }

    public double getCombustivel() { return combustivel; }
}