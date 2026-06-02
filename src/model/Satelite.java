package model;

import abstracts.EquipamentoEspacial;
import interfaces.Rastreavel;

public class Satelite extends EquipamentoEspacial implements Rastreavel {
    private String orbita;
    private String localizacao;
    private double precisaoSinal;

    public Satelite(int id, String nome, String status, String orbita, String localizacao, double precisaoSinal) {
        super(id, nome, status);
        this.orbita = orbita;
        this.localizacao = localizacao;
        this.precisaoSinal = precisaoSinal;
    }

    public String getOrbita() {
        return orbita;
    }

    public double getPrecisaoSinal() {
        return precisaoSinal;
    }

    public void setPrecisaoSinal(double precisaoSinal) {
        this.precisaoSinal = precisaoSinal;
    }

    @Override
    public String obterLocalizacao() {
        return localizacao;
    }

    @Override
    public void atualizarLocalizacao(String novaLocalizacao) {
        this.localizacao = novaLocalizacao;
    }

    @Override
    public String diagnosticar() {
        if (precisaoSinal >= 80) {
            return "Satelite operando bem, com sinal confiavel.";
        }
        return "Satelite com sinal abaixo do ideal. Recomenda-se recalibracao.";
    }

    @Override
    public String exibirResumo() {
        return super.exibirResumo() + " | Orbita: " + orbita + " | Localizacao: " + localizacao
                + " | Precisao: " + precisaoSinal + "%";
    }
}
