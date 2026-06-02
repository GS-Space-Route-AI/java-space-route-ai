# Documento explicativo - Space Route AI

## Problema escolhido

Missoes entre a Terra e Marte precisam lidar com distancia, radiacao solar, meteoros, falhas de comunicacao e mudancas no ambiente espacial. O problema escolhido foi criar uma simulacao simples de uma central que acompanha esses riscos usando satelites e sensores.

## Objetivo da solucao

O objetivo e calcular uma rota segura da Terra ate Marte, mostrando recomendacoes e alertas com base nas leituras dos sensores. A IA do projeto foi representada de forma simplificada por regras de analise de risco.

## Relacao com o ODS 9

O ODS 9 fala sobre industria, inovacao e infraestrutura. O projeto se encaixa nesse tema por representar uma infraestrutura digital conectada, com monitoramento, automacao e apoio a decisao para uma missao espacial.

## Modelagem

A classe abstrata `EquipamentoEspacial` representa qualquer equipamento usado pela central. Dela saem as classes `Satelite` e `SensorEspacial`.

O `Satelite` guarda informacoes de orbita, localizacao e precisao do sinal. O `SensorEspacial` guarda leituras de radiacao e meteoros, calculando um nivel de risco.

A classe `CentralControle` junta os dados dos equipamentos, calcula rotas, gera alertas e cria um relatorio. As classes `Nave`, `Rota` e `Alerta` ajudam a organizar os dados do sistema.

## Conceitos de Java

- Encapsulamento: atributos privados e acesso por metodos publicos.
- Heranca: `Satelite` e `SensorEspacial` herdam de `EquipamentoEspacial`.
- Classe abstrata: `EquipamentoEspacial`.
- Interfaces: `Rastreavel` e `Monitoravel`.
- Sobrescrita: metodos `diagnosticar` e `exibirResumo`.
- Sobrecarga: metodos `calcularRota` na classe `CentralControle`.
- Interacao com usuario: menu de console com `Scanner`.

## Prints da aplicacao

Colocar aqui prints do terminal depois de executar:

1. Menu principal.
2. Lista de equipamentos.
3. Calculo de rota.
4. Relatorio simples.

## Conclusao

O projeto mostra uma versao simples de uma plataforma inteligente de infraestrutura espacial. Mesmo sem banco de dados ou API, ele demonstra os principais conceitos de Programacao Orientada a Objetos pedidos no trabalho.
