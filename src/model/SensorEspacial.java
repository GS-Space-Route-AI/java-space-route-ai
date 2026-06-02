package model;

import abstracts.EquipamentoEspacial;
import interfaces.Monitoravel;

public class SensorEspacial extends EquipamentoEspacial implements Monitoravel {
    private String tipoLeitura;
    private double intensidadeRadiacao;
    private double desvioMeteoros;

    public SensorEspacial(int id, String nome, String status, String tipoLeitura, double intensidadeRadiacao,
            double desvioMeteoros) {
        super(id, nome, status);
        this.tipoLeitura = tipoLeitura;
        this.intensidadeRadiacao = intensidadeRadiacao;
        this.desvioMeteoros = desvioMeteoros;
    }

    public String getTipoLeitura() {
        return tipoLeitura;
    }

    public double getIntensidadeRadiacao() {
        return intensidadeRadiacao;
    }

    public double getDesvioMeteoros() {
        return desvioMeteoros;
    }

    public void atualizarLeituras(double intensidadeRadiacao, double desvioMeteoros) {
        this.intensidadeRadiacao = intensidadeRadiacao;
        this.desvioMeteoros = desvioMeteoros;
    }

    @Override
    public double calcularRisco() {
        return (intensidadeRadiacao * 0.6) + (desvioMeteoros * 0.4);
    }

    @Override
    public String gerarAlerta() {
        double risco = calcularRisco();

        if (risco >= 75) {
            return "ALTO: risco de imprevisto na rota. Ajustar trajeto antes do lancamento.";
        }
        if (risco >= 45) {
            return "MEDIO: acompanhar dados dos sensores antes de confirmar a rota.";
        }
        return "BAIXO: rota esta dentro de um nivel aceitavel de seguranca.";
    }

    @Override
    public String diagnosticar() {
        return "Sensor lendo " + tipoLeitura + " com risco calculado em " + String.format("%.2f", calcularRisco());
    }

    @Override
    public String exibirResumo() {
        return super.exibirResumo() + " | Tipo: " + tipoLeitura + " | Radiacao: " + intensidadeRadiacao
                + " | Meteoros: " + desvioMeteoros;
    }
}
