package model;

public class Nave {
    private String nome;
    private double combustivel;
    private double velocidadeMedia;

    public Nave(String nome, double combustivel, double velocidadeMedia) {
        this.nome = nome;
        this.combustivel = combustivel;
        this.velocidadeMedia = velocidadeMedia;
    }

    public String getNome() {
        return nome;
    }

    public double getCombustivel() {
        return combustivel;
    }

    public double getVelocidadeMedia() {
        return velocidadeMedia;
    }

    public void setCombustivel(double combustivel) {
        this.combustivel = combustivel;
    }

    public String exibirResumo() {
        return "Nave: " + nome + " | Combustivel: " + combustivel + "% | Velocidade media: "
                + velocidadeMedia + " km/s";
    }
}
