package model;

public class Rota {
    private String origem;
    private String destino;
    private double distanciaMilhoesKm;
    private double risco;
    private String recomendacao;

    public Rota(String origem, String destino, double distanciaMilhoesKm, double risco, String recomendacao) {
        this.origem = origem;
        this.destino = destino;
        this.distanciaMilhoesKm = distanciaMilhoesKm;
        this.risco = risco;
        this.recomendacao = recomendacao;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public double getDistanciaMilhoesKm() {
        return distanciaMilhoesKm;
    }

    public double getRisco() {
        return risco;
    }

    public String getRecomendacao() {
        return recomendacao;
    }

    public String exibirResumo() {
        return "Rota " + origem + " -> " + destino + " | Distancia: " + distanciaMilhoesKm
                + " milhoes de km | Risco: " + String.format("%.2f", risco) + " | " + recomendacao;
    }
}
