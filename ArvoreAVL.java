/**
 * Trabalho de Estruturas de Dados 2 - Unipê
 * Professor: Edkallen
 * Integrante: Ryan B. Lustosa
 * Tema: Árvores AVL (Autobalanceamento, Fator de Balanceamento e Rotações)
 */
public class ArvoreAVL {

    // Classe interna que representa cada nó da Árvore AVL
    static class NoAVL {
        int chave;
        int altura;
        NoAVL esquerda;
        NoAVL direita;

        NoAVL(int chave) {
            this.chave = chave;
            // Todo nó recém-inserido começa como folha, logo tem altura 1
            this.altura = 1;
        }
    }

    private NoAVL raiz;

    // Retorna a altura de um nó de forma segura (evita NullPointerException)
    private int altura(NoAVL no) {
        return (no == null) ? 0 : no.altura;
    }

    // Calcula o Fator de Balanceamento (FB = Altura Esquerda - Altura Direita)
    private int getFatorBalanceamento(NoAVL no) {
        if (no == null) return 0;
        return altura(no.esquerda) - altura(no.direita);
    }

    // Atualiza a altura de um nó com base na maior altura entre seus filhos
    private void atualizarAltura(NoAVL no) {
        no.altura = 1 + Math.max(altura(no.esquerda), altura(no.direita));
    }

    /**
     * Rotação Simples à Direita (Corrige desbalanceamento Esquerda-Esquerda / LL)
     *        y                               x
     *       / \     Rotação à Direita       / \
     *      x   T3   ----------------->     T1  y
     *     / \                                 / \
     *    T1  T2                              T2  T3
     */
    private NoAVL rotacionarDireita(NoAVL y) {
        NoAVL x = y.esquerda;
        NoAVL T2 = x.direita; // Subárvore intermediária que será realocada

        // Executa o giro dos ponteiros
        x.direita = y;
        y.esquerda = T2;

        // Recalcula as alturas (primeiro de 'y', que desceu, depois de 'x', que subiu)
        atualizarAltura(y);
        atualizarAltura(x);

        // Retorna a nova raiz desta subárvore
        return x;
    }

    /**
     * Rotação Simples à Esquerda (Corrige desbalanceamento Direita-Direita / RR)
     *      x                                 y
     *     / \     Rotação à Esquerda        / \
     *    T1  y    ------------------>      x   T3
     *       / \                           / \
     *      T2  T3                        T1  T2
     */
    private NoAVL rotacionarEsquerda(NoAVL x) {
        NoAVL y = x.direita;
        NoAVL T2 = y.esquerda; // Subárvore intermediária que será realocada

        // Executa o giro dos ponteiros
        y.esquerda = x;
        x.direita = T2;

        // Recalcula as alturas (primeiro de 'x', que desceu, depois de 'y', que subiu)
        atualizarAltura(x);
        atualizarAltura(y);

        // Retorna a nova raiz desta subárvore
        return y;
    }

    // Método público para inserir uma chave na árvore
    public void inserir(int chave) {
        raiz = inserirRecursivo(raiz, chave);
    }

    // Inserção recursiva com reequilíbrio automático na volta da pilha de chamadas
    private NoAVL inserirRecursivo(NoAVL no, int chave) {
        // 1. Inserção padrão de Árvore Binária de Busca (BST)
        if (no == null) {
            return new NoAVL(chave);
        }

        if (chave < no.chave) {
            no.esquerda = inserirRecursivo(no.esquerda, chave);
        } else if (chave > no.chave) {
            no.direita = inserirRecursivo(no.direita, chave);
        } else {
            // Chaves duplicadas não são permitidas na BST/AVL
            return no;
        }

        // 2. Atualiza a altura deste ancestral após a inserção do filho
        atualizarAltura(no);

        // 3. Verifica o Fator de Balanceamento para detectar desiquilíbrios
        int fb = getFatorBalanceamento(no);

        // Caso 1: Esquerda-Esquerda (LL) -> Sinais positivos (+2 e +1)
        if (fb > 1 && chave < no.esquerda.chave) {
            System.out.println("[Rotação LL] Simples à Direita aplicada no nó " + no.chave);
            return rotacionarDireita(no);
        }

        // Caso 2: Direita-Direita (RR) -> Sinais negativos (-2 e -1)
        if (fb < -1 && chave > no.direita.chave) {
            System.out.println("[Rotação RR] Simples à Esquerda aplicada no nó " + no.chave);
            return rotacionarEsquerda(no);
        }

        // Caso 3: Esquerda-Direita (LR) -> Sinais opostos (+2 e -1) formam "joelho"
        if (fb > 1 && chave > no.esquerda.chave) {
            System.out.println("[Rotação LR] Dupla (Esquerda-Direita) aplicada no nó " + no.chave);
            no.esquerda = rotacionarEsquerda(no.esquerda);
            return rotacionarDireita(no);
        }

        // Caso 4: Direita-Esquerda (RL) -> Sinais opostos (-2 e +1) formam "joelho"
        if (fb < -1 && chave < no.direita.chave) {
            System.out.println("[Rotação RL] Dupla (Direita-Esquerda) aplicada no nó " + no.chave);
            no.direita = rotacionarDireita(no.direita);
            return rotacionarEsquerda(no);
        }

        // Retorna o ponteiro do nó (inalterado se já estava balanceado)
        return no;
    }

    // Busca eficiente em O(log n)
    public boolean buscar(int chave) {
        NoAVL atual = raiz;
        while (atual != null) {
            if (chave == atual.chave) return true;
            atual = (chave < atual.chave) ? atual.esquerda : atual.direita;
        }
        return false;
    }

    // Percurso Pré-Ordem (Raiz -> Esquerda -> Direita) - Útil para ver a topologia
    public void exibirPreOrdem() {
        preOrdemRecursivo(raiz);
        System.out.println();
    }

    private void preOrdemRecursivo(NoAVL no) {
        if (no != null) {
            System.out.print(no.chave + "(FB:" + getFatorBalanceamento(no) + ") ");
            preOrdemRecursivo(no.esquerda);
            preOrdemRecursivo(no.direita);
        }
    }

    // Percurso Em-Ordem (Esquerda -> Raiz -> Direita) - Imprime elementos ordenados
    public void exibirEmOrdem() {
        emOrdemRecursivo(raiz);
        System.out.println();
    }

    private void emOrdemRecursivo(NoAVL no) {
        if (no != null) {
            emOrdemRecursivo(no.esquerda);
            System.out.print(no.chave + " ");
            emOrdemRecursivo(no.direita);
        }
    }

    public static void main(String[] args) {
        ArvoreAVL avl = new ArvoreAVL();

        // Sequência ordenada proposital: degeneraria uma BST comum em O(n)
        int[] valores = {10, 20, 30, 40, 50, 25};

        System.out.println("=== INSERINDO ELEMENTOS NA ÁRVORE AVL ===");
        for (int valor : valores) {
            System.out.println("-> Inserindo: " + valor);
            avl.inserir(valor);
        }

        System.out.println("\n=== ESTADO FINAL DA ÁRVORE ===");
        System.out.println("Raiz atual     : " + avl.raiz.chave);
        System.out.println("Altura total   : " + avl.altura(avl.raiz) + " (BST comum teria altura 6)");

        System.out.print("Pré-Ordem (Nós e FB): ");
        avl.exibirPreOrdem();

        System.out.print("Em-Ordem (Ordenado) : ");
        avl.exibirEmOrdem();

        System.out.println("\n=== TESTE DE BUSCA O(log n) ===");
        System.out.println("Busca pelo valor 25: " + (avl.buscar(25) ? "Encontrado!" : "Não encontrado"));
        System.out.println("Busca pelo valor 99: " + (avl.buscar(99) ? "Encontrado!" : "Não encontrado"));
    }
}