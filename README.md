# Trabalho de Estruturas de Dados 2 - Unipê - Prof. Edkallen - Árvores AVL - Ryan B. Lustosa

Repositório oficial contendo o código-fonte comentado e a apresentação interativa desenvolvidos para a avaliação da disciplina de **Estruturas de Dados 2**.

## 📋 Informações do Trabalho

* **Instituição:** Unipê — Centro Universitário de João Pessoa
* **Disciplina:** Estruturas de Dados 2
* **Professor:** Edkallen
* **Integrante:** Ryan B. Lustosa
* **Tema:** Árvores AVL (Autobalanceamento, Fator de Balanceamento, Rotações Simples e Duplas e Comparação com BST)
* **Link do Vídeo Explicativo:** [INSIRA AQUI O LINK DO SEU VÍDEO NO YOUTUBE]

---

## 🧠 Sobre o Tema: Árvores AVL

Criada em 1962 por **Adelson-Velsky e Landis**, a **Árvore AVL** foi a primeira estrutura de Árvore Binária de Busca (BST) autobalanceável da Ciência da Computação.

Enquanto uma BST tradicional pode degenerar em uma lista encadeada com complexidade $O(n)$ ao receber dados já ordenados, a Árvore AVL garante que, para qualquer nó, a diferença de altura entre suas subárvores esquerda e direita — chamada de **Fator de Balanceamento ($FB$)** — permaneça sempre no conjunto $\{-1, 0, +1\}$.

Quando uma inserção viola essa regra ($|FB| = 2$), a estrutura aplica automaticamente uma das quatro rotações em tempo constante $O(1)$:
1. **Rotação Simples à Direita (LL):** Corrige desbalanceamento à esquerda com sinais iguais ($+2$ e $+1$).
2. **Rotação Simples à Esquerda (RR):** Corrige desbalanceamento à direita com sinais iguais ($-2$ e $-1$).
3. **Rotação Dupla Esquerda-Direita (LR):** Corrige "joelho" com sinais opostos ($+2$ e $-1$).
4. **Rotação Dupla Direita-Esquerda (RL):** Corrige "joelho" com sinais opostos ($-2$ e $+1$).

---

## 📂 Estrutura do Repositório

* `ArvoreAVL.java` — Implementação completa e comentada da Árvore AVL em Java, incluindo cálculo de altura, Fator de Balanceamento, rotações simples/duplas, inserção recursiva, busca em $O(\log n)$ e percursos.
* `avl-tree-ed2.html` *(opcional, caso suba os slides)* — Apresentação animada com simulador visual interativo de Árvore AVL.

---

## 🚀 Como Compilar e Executar o Código

### Pré-requisitos
* **Java Development Kit (JDK)** versão 11 ou superior instalado e configurado no `PATH`.

### Passo a passo no Terminal

1. **Clone este repositório** (ou baixe o arquivo `ArvoreAVL.java`):
   ```bash
   git clone https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git
   cd SEU-REPOSITORIO
   ```

2. **Compile o código-fonte:**
   ```bash
   javac ArvoreAVL.java
   ```

3. **Execute o programa:**
   ```bash
   java ArvoreAVL
   ```

### Saída Esperada
```text
=== INSERINDO ELEMENTOS NA ÁRVORE AVL ===
-> Inserindo: 10
-> Inserindo: 20
-> Inserindo: 30
[Rotação RR] Simples à Esquerda aplicada no nó 10
-> Inserindo: 40
-> Inserindo: 50
[Rotação RR] Simples à Esquerda aplicada no nó 30
-> Inserindo: 25
[Rotação RL] Dupla (Direita-Esquerda) aplicada no nó 20

=== ESTADO FINAL DA ÁRVORE ===
Raiz atual     : 30
Altura total   : 3 (BST comum teria altura 6)
Pré-Ordem (Nós e FB): 30(FB:0) 20(FB:0) 10(FB:0) 25(FB:0) 40(FB:-1) 50(FB:0) 
Em-Ordem (Ordenado) : 10 20 25 30 40 50 

=== TESTE DE BUSCA O(log n) ===
Busca pelo valor 25: Encontrado!
Busca pelo valor 99: Não encontrado
```
