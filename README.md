# Calculadora de Caixa d'Água

Programa de console em Java que ajuda a planejar uma caixa d'água cilíndrica residencial. A partir de alguns dados simples, ele calcula o tamanho recomendado do reservatório, as dimensões da caixa e a pressão da água.

Projeto desenvolvido para praticar os conceitos iniciais da linguagem Java.

## Funcionalidades

- **Dimensionamento do reservatório**: a partir do número de moradores, recomenda quantos litros a caixa deve ter.
- **Dimensões da caixa**: calcula o raio, o volume e a altura necessária da caixa a partir da capacidade e do diâmetro.
- **Altura de instalação**: indica a que altura instalar a caixa para garantir uma pressão confortável.
- **Pressão da água**: a partir da altura da casa, calcula a pressão no térreo, em mca e em kPa.

## Conceitos de Java aplicados

- Estrutura de uma aplicação Java (classe e método `main`)
- Variáveis e tipos básicos (`double` e `int`)
- Entrada de dados com `Scanner` (`nextDouble` e `nextInt`)
- Expressões aritméticas
- Funções matemáticas (`Math.PI` e `Math.pow`)
- Casting (conversão de tipos)
- Saída de dados formatada com `printf` (`%.2f`, `%.0f` e `%d`)

## Fórmulas principais

Dimensionamento do reservatório:
```
litros recomendados = numero de pessoas x consumo por pessoa x dias de reserva
```

Altura da caixa (invertendo a fórmula do volume do cilindro):
```
altura = volume / (PI * raio ao quadrado)
```

Pressão no térreo (coluna de água):
```
pressao = altura da casa + altura da caixa
```

## Valores de referência utilizados

- Consumo por pessoa: 150 litros por dia
- Dias de reserva: 1 dia
- Pressão confortável de referência: 5 mca
- Conversão: 1 mca equivale a cerca de 9,81 kPa

## Como executar (a partir do código)

**Pelo IntelliJ IDEA:** abra o projeto e rode a classe `Main` (botão de play ou `Shift + F10`).

**Pelo terminal:**

1. Tenha o JDK instalado (versão 21 ou superior).
2. Compile:
   ```
   javac Main.java
   ```
3. Execute:
   ```
   java Main
   ```

Use ponto nos números decimais (ex: `1.0`) e número inteiro na quantidade de pessoas (ex: `4`).

## Versão executável (sem precisar de Java instalado)

O projeto pode ser empacotado num executável que já traz o Java embutido, usando a ferramenta `jpackage` (que vem junto com o JDK). Assim, outra pessoa consegue rodar o programa sem instalar nada, apenas abrindo o `.exe` numa janela de console. O executável é gerado com `jpackage --type app-image` e distribuído como uma pasta compactada.

## Exemplo de uso

```
Quantas pessoas moram na casa? 4
Quantos litros tem? 1000
qual é o diametro? 1.0
Qual a altura da casa, em metros? 6

---Resultados---
Raio: 0.50 metros
Volume: 1.00 metros cúbicos
Área da base: 0.79 metros quadrados
A altura da caixa (tamanho dela): 1.27 metros
A altura de instalação (distancia do chão): 3.73 metros
Pressao recomendada usada: 5 mca
Com uma casa de 6.00 metros, a pressao no terreo e de 7.27 mca (71.4 kPa)
Para 4 pessoas, o reservatorio recomendado e de 600 litros

Pressione Enter para sair...
```

## Observação

Os cálculos são versões simplificadas, voltadas para fins de estudo, e não substituem um projeto de engenharia hidráulica real. Os valores de referência seguem a ideia da norma NBR 5626, mas de forma aproximada.

## Autora

Anna Clara Santos Cavalcante
[github.com/Annna-sys](https://github.com/Annna-sys)
