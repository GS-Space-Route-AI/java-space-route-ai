package app;

import java.util.Scanner;

import model.Nave;
import model.Rota;
import model.SensorEspacial;
import service.CentralControle;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CentralControle central = new CentralControle();
        central.carregarDadosIniciais();

        Nave nave = new Nave("Prometheus I", 78, 24.5);
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro(scanner, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    listarEquipamentos(central);
                    break;
                case 2:
                    atualizarSensor(scanner, central);
                    break;
                case 3:
                    calcularRota(scanner, central, nave);
                    break;
                case 4:
                    System.out.println(central.gerarAlertaGeral().exibir());
                    break;
                case 5:
                    System.out.println(central.gerarRelatorio());
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== Space Route AI ===");
        System.out.println("1 - Listar satelites e sensores");
        System.out.println("2 - Atualizar leitura de sensor");
        System.out.println("3 - Calcular rota Terra-Marte");
        System.out.println("4 - Ver alerta geral");
        System.out.println("5 - Gerar relatorio simples");
        System.out.println("0 - Sair");
    }

    private static void listarEquipamentos(CentralControle central) {
        for (int i = 0; i < central.getEquipamentos().size(); i++) {
            System.out.println((i + 1) + " - " + central.getEquipamentos().get(i).exibirResumo());
        }
    }

    private static void atualizarSensor(Scanner scanner, CentralControle central) {
        listarEquipamentos(central);
        int posicao = lerInteiro(scanner, "Digite o numero do sensor: ") - 1;

        if (posicao < 0 || posicao >= central.getEquipamentos().size()
                || !(central.getEquipamentos().get(posicao) instanceof SensorEspacial)) {
            System.out.println("Esse item nao e um sensor valido.");
            return;
        }

        double radiacao = lerDouble(scanner, "Nova intensidade de radiacao (0 a 100): ");
        double meteoros = lerDouble(scanner, "Novo risco de meteoros (0 a 100): ");

        SensorEspacial sensor = (SensorEspacial) central.getEquipamentos().get(posicao);
        sensor.atualizarLeituras(radiacao, meteoros);
        System.out.println("Leituras atualizadas.");
        System.out.println(sensor.gerarAlerta());
    }

    private static void calcularRota(Scanner scanner, CentralControle central, Nave nave) {
        System.out.println(nave.exibirResumo());
        double distancia = lerDouble(scanner, "Distancia ate Marte em milhoes de km (0 para usar 225): ");

        Rota rota;
        if (distancia <= 0) {
            rota = central.calcularRota(nave);
        } else {
            rota = central.calcularRota(nave, distancia);
        }

        System.out.println(rota.exibirResumo());
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um numero inteiro: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double lerDouble(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextDouble()) {
            System.out.print("Digite um numero valido: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
