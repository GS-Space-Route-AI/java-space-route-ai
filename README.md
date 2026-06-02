# Space Route AI

Projeto Java para a Global Solution de Domain Driven Design. A ideia do sistema e simular uma central inteligente que usa satelites e sensores espaciais para calcular rotas seguras da Terra ate Marte.

O sistema trabalha com dados simples de radiacao, meteoros, combustivel da nave e leitura dos equipamentos. Com isso ele gera alertas, recomenda rotas e mostra um relatorio para apoiar a tomada de decisao.

## Integrantes

- Nome do integrante 1 - RM563266
- Nome do integrante 2 - RM561818
- Nome do integrante 3 - RM561657

## Relacao com o ODS 9

O projeto se relaciona com o ODS 9 porque usa inovacao, infraestrutura inteligente, automacao e servicos conectados. A proposta mostra como sistemas digitais podem apoiar missoes espaciais, monitorando riscos e ajudando no planejamento de rotas.

## Conceitos de Java usados

- Classes com atributos privados, construtores, getters e setters.
- Encapsulamento nas entidades principais.
- Heranca com `Satelite` e `SensorEspacial` herdando de `EquipamentoEspacial`.
- Classe abstrata em `EquipamentoEspacial`.
- Interfaces `Rastreavel` e `Monitoravel`.
- Sobrescrita de metodos com `@Override`.
- Sobrecarga de metodos em `calcularRota`.
- Menu no console usando `Scanner`.
- Organizacao por pacotes.

## Como executar

No terminal, dentro da pasta do projeto:

```bash
javac -d out src/interfaces/*.java src/abstracts/*.java src/model/*.java src/service/*.java src/app/*.java
java -cp out app.Main
```

## Funcionalidades

- Listar satelites e sensores.
- Atualizar leituras dos sensores.
- Calcular rota da Terra ate Marte.
- Gerar alerta geral de risco.
- Gerar relatorio simples da central.

## Estrutura

```text
src/
  app/
  abstracts/
  interfaces/
  model/
  service/
docs/
```

## Perguntas discursivas

1. Onde a heranca foi utilizada no projeto e por que ela faz sentido nesse contexto?

A heranca foi usada nas classes `Satelite` e `SensorEspacial`, que herdam de `EquipamentoEspacial`. Isso faz sentido porque os dois sao equipamentos usados pela central, possuem id, nome e status, mas cada um tem comportamentos especificos.

2. Qual foi a diferenca entre a interface e a classe abstrata utilizadas no projeto?

A classe abstrata guarda dados e comportamentos comuns dos equipamentos. Ja as interfaces representam comportamentos que uma classe pode implementar, como rastrear localizacao ou monitorar risco.

3. Onde ocorreu sobrescrita de metodos no sistema?

A sobrescrita ocorreu em metodos como `diagnosticar` e `exibirResumo`, implementados de forma diferente em `Satelite` e `SensorEspacial`.

4. Onde ocorreu sobrecarga de metodos no sistema?

A sobrecarga ocorreu na classe `CentralControle`, nos metodos `calcularRota(Nave nave)` e `calcularRota(Nave nave, double distanciaMilhoesKm)`.

5. Como esse projeto poderia evoluir futuramente para uma aplicacao maior?

Ele poderia evoluir com banco de dados, API, painel web, integracao com dados reais de agencias espaciais e um modelo de IA mais completo para prever riscos com mais precisao.
