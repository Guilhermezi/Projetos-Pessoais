# 🗼 Torre de Hanói em Java

Este é um projeto simples em Java que resolve o famoso quebra-cabeça matemático da **Torre de Hanói** utilizando o conceito de **recursividade**. O programa calcula e exibe o passo a passo exato de movimentação dos discos entre as torres, além de contabilizar o total de movimentos realizados.

## 📋 Sobre o Desafio

A Torre de Hanói consiste em três torres (A, B e C) e um número *n* de discos de tamanhos diferentes. O objetivo é mover todos os discos da torre inicial (A) para a torre de destino (C), seguindo três regras:
1. Apenas um disco pode ser movido por vez.
2. Cada movimento consiste em pegar o disco superior de uma das torres e movê-lo para outra torre.
3. Nenhum disco maior pode ser colocado em cima de um disco menor.

A quantidade ideal de movimentos para resolver o problema segue a fórmula matemática: **2ⁿ - 1** (onde *n* é o número de discos). Para 4 discos, o programa realiza exatamente 15 movimentos.

## 🚀 Como Funciona o Algoritmo?

O código divide o problema em 3 passos lógicos principais através da recursão:
1. **Passo 1:** Move os `n-1` discos menores da torre **Origem** para a torre **Auxiliar**.
2. **Passo 2:** Move o maior disco restante diretamente da **Origem** para o **Destino**.
3. **Passo 3:** Move os `n-1` discos que estavam na torre **Auxiliar** para cima do disco maior no **Destino**.

## 🛠️ Tecnologias Utilizadas

* **Java SE**

## 💻 Estrutura do Código

O projeto conta com uma única classe `Main` contendo:
* `main()`: Ponto de entrada do programa onde definimos o número de discos e iniciamos o contador.
* `torresDeHanoi()`: O método recursivo que altera os papéis das torres dinamicamente a cada chamada para encontrar a rota correta.
* `contador`: Uma variável global (`static int`) utilizada para monitorar e acumular a quantidade de passos executados por todas as ramificações da recursão.

## 🏃 Como Executar o Projeto

1. Certifique-se de ter o Java instalado em sua máquina (`java -version`).
2. copie o código do arquivo principal em um novo aquivo java.
3. Compile o arquivo com o terminal:
   ```bash
   javac Main.java
   ```
4. Execute o programa compilado:
   ```bash
   java Main
   ```

## 📊 Exemplo de Saída (Output para 4 discos)

```text
Mover disco 1 da torre A para a torre B
Mover disco 2 da torre A para a torre C
Mover disco 1 da torre B para a torre C
...
Mover disco 1 da torre B para a torre C
Total de movimentos: 15
```

---
Desenvolvido para fins de estudo sobre Estrutura de Dados e Recursividade em Java. 💻✨
