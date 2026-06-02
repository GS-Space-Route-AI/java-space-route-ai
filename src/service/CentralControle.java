package service;

import java.util.ArrayList;
import java.util.List;

import abstracts.EquipamentoEspacial;
import model.Alerta;
import model.Nave;
import model.Rota;
import model.Satelite;
import model.SensorEspacial;

public class CentralControle {
    private List<EquipamentoEspacial> equipamentos;
    private List<Rota> rotasCalculadas;

    public CentralControle() {
        equipamentos = new ArrayList<>();
        rotasCalculadas = new ArrayList<>();
    }

    public void adicionarEquipamento(EquipamentoEspacial equipamento) {
        equipamentos.add(equipamento);
    }

    public List<EquipamentoEspacial> getEquipamentos() {
        return equipamentos;
    }

    public List<Rota> getRotasCalculadas() {
        return rotasCalculadas;
    }

    public Rota calcularRota(Nave nave) {
        return calcularRota(nave, 225.0);
    }

    public Rota calcularRota(Nave nave, double distanciaMilhoesKm) {
        double riscoMedio = calcularRiscoMedio();
        String recomendacao = gerarRecomendacao(nave, riscoMedio);

        Rota rota = new Rota("Terra", "Marte", distanciaMilhoesKm, riscoMedio, recomendacao);
        rotasCalculadas.add(rota);
        return rota;
    }

    public Alerta gerarAlertaGeral() {
        double risco = calcularRiscoMedio();

        if (risco >= 75) {
            return new Alerta("CRITICO", "A IA recomenda pausar a missao e recalcular a janela de voo.");
        }
        if (risco >= 45) {
            return new Alerta("ATENCAO", "A rota pode ser usada, mas precisa de monitoramento em tempo real.");
        }
        return new Alerta("NORMAL", "Nao existem sinais fortes de tragedia ou falha no momento.");
    }

    public String gerarRelatorio() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("RELATORIO DA CENTRAL SPACE ROUTE AI\n");
        relatorio.append("Equipamentos cadastrados: ").append(equipamentos.size()).append("\n");

        for (EquipamentoEspacial equipamento : equipamentos) {
            relatorio.append("- ").append(equipamento.exibirResumo()).append("\n");
            relatorio.append("  Diagnostico: ").append(equipamento.diagnosticar()).append("\n");
        }

        relatorio.append("Rotas calculadas: ").append(rotasCalculadas.size()).append("\n");
        for (Rota rota : rotasCalculadas) {
            relatorio.append("- ").append(rota.exibirResumo()).append("\n");
        }

        relatorio.append("Alerta geral: ").append(gerarAlertaGeral().exibir());
        return relatorio.toString();
    }

    private double calcularRiscoMedio() {
        double soma = 0;
        int sensores = 0;

        for (EquipamentoEspacial equipamento : equipamentos) {
            if (equipamento instanceof SensorEspacial) {
                SensorEspacial sensor = (SensorEspacial) equipamento;
                soma += sensor.calcularRisco();
                sensores++;
            }
        }

        if (sensores == 0) {
            return 30;
        }

        return soma / sensores;
    }

    private String gerarRecomendacao(Nave nave, double risco) {
        if (nave.getCombustivel() < 40) {
            return "Recomendacao: abastecer melhor antes da viagem.";
        }
        if (risco >= 75) {
            return "Recomendacao: rota insegura, aguardar novos dados dos satelites.";
        }
        if (risco >= 45) {
            return "Recomendacao: usar rota alternativa e manter sensores ativos.";
        }
        return "Recomendacao: rota favoravel para a janela atual.";
    }

    public void carregarDadosIniciais() {
        adicionarEquipamento(new Satelite(1, "Ares-Map 1", "Ativo", "Orbita baixa da Terra", "Setor Leste", 91));
        adicionarEquipamento(new Satelite(2, "Mars-Link 2", "Ativo", "Orbita de transferencia", "Corredor Terra-Marte", 84));
        adicionarEquipamento(new SensorEspacial(3, "Sensor Helios", "Ativo", "Radiacao solar", 38, 22));
        adicionarEquipamento(new SensorEspacial(4, "Sensor Meteor", "Ativo", "Particulas e meteoros", 47, 54));
    }
}
