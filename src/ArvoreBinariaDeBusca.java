public class ArvoreBinariaDeBusca {

    No raiz;

    // === INSERÇÃO ===

    public void inserir(int valor) {
        raiz = inserirRec(raiz, valor);
    }

    private No inserirRec(No no, int valor) {
        if (no == null) return new No(valor);

        if (valor < no.valor)
            no.esquerda = inserirRec(no.esquerda, valor);
        else if (valor > no.valor)
            no.direita = inserirRec(no.direita, valor);
        else
            System.out.println("   [!] Valor " + valor + " duplicado. Ignorado.");

        return no;
    }

    // === BUSCA ===

    public boolean buscar(int valor) {
        return buscarRec(raiz, valor);
    }

    private boolean buscarRec(No no, int valor) {
        if (no == null) return false;
        if (valor == no.valor) return true;
        return valor < no.valor ? buscarRec(no.esquerda, valor) : buscarRec(no.direita, valor);
    }

    // === REMOÇÃO ===

    public void remover(int valor) {
        raiz = removerRec(raiz, valor);
    }

    private No removerRec(No no, int valor) {
        if (no == null) {
            System.out.println("   [!] Valor " + valor + " nao encontrado.");
            return null;
        }

        if (valor < no.valor) {
            no.esquerda = removerRec(no.esquerda, valor);
        } else if (valor > no.valor) {
            no.direita = removerRec(no.direita, valor);
        } else {
            // Caso 1: folha
            if (no.esquerda == null && no.direita == null) {
                System.out.println("   [Caso 1] Removendo folha: " + valor);
                return null;
            }
            // Caso 2: um filho
            if (no.esquerda == null) {
                System.out.println("   [Caso 2] Removendo " + valor + " (1 filho)");
                return no.direita;
            }
            if (no.direita == null) {
                System.out.println("   [Caso 2] Removendo " + valor + " (1 filho)");
                return no.esquerda;
            }
            // Caso 3: dois filhos — substitui pelo sucessor em-ordem
            int sucessor = encontrarMinimo(no.direita);
            System.out.println("   [Caso 3] Removendo " + valor + " (2 filhos). Sucessor: " + sucessor);
            no.valor = sucessor;
            no.direita = removerRec(no.direita, sucessor);
        }
        return no;
    }

    // === PERCURSOS ===

    public void preOrdem() {
        System.out.print("   Pre-Ordem:  ");
        preOrdemRec(raiz);
        System.out.println();
    }

    private void preOrdemRec(No no) {
        if (no == null) return;
        System.out.print(no.valor + " ");
        preOrdemRec(no.esquerda);
        preOrdemRec(no.direita);
    }

    public void emOrdem() {
        System.out.print("   Em-Ordem:   ");
        emOrdemRec(raiz);
        System.out.println();
    }

    private void emOrdemRec(No no) {
        if (no == null) return;
        emOrdemRec(no.esquerda);
        System.out.print(no.valor + " ");
        emOrdemRec(no.direita);
    }

    public void posOrdem() {
        System.out.print("   Pos-Ordem:  ");
        posOrdemRec(raiz);
        System.out.println();
    }

    private void posOrdemRec(No no) {
        if (no == null) return;
        posOrdemRec(no.esquerda);
        posOrdemRec(no.direita);
        System.out.print(no.valor + " ");
    }

    // === MÍNIMO / MÁXIMO ===

    public int encontrarMinimo(No no) {
        while (no.esquerda != null) no = no.esquerda;
        return no.valor;
    }

    public int encontrarMaximo(No no) {
        while (no.direita != null) no = no.direita;
        return no.valor;
    }

    // === ALTURA E CONTAGEM ===

    public int altura(No no) {
        if (no == null) return -1;
        return 1 + Math.max(altura(no.esquerda), altura(no.direita));
    }

    public int contarNos(No no) {
        if (no == null) return 0;
        return 1 + contarNos(no.esquerda) + contarNos(no.direita);
    }

    // === EXIBIÇÃO VISUAL ===

    public void exibirArvore() {
        if (raiz == null) {
            System.out.println("   [Arvore vazia]");
            return;
        }
        System.out.println("\n   Estrutura da Arvore:");
        exibirRec(raiz, "", true, true);
    }

    private void exibirRec(No no, String prefixo, boolean ehUltimo, boolean ehRaiz) {
        if (no == null) return;

        if (no.direita != null) {
            String p = prefixo + (ehRaiz || ehUltimo ? "       " : "   │   ");
            exibirRec(no.direita, p, true, false);
        }

        if (ehRaiz)
            System.out.println(prefixo + "   " + no.valor + " (raiz)");
        else
            System.out.println(prefixo + (ehUltimo ? "   ┌── " : "   └── ") + no.valor);

        if (no.esquerda != null) {
            String p = prefixo + (ehRaiz ? "       " : (ehUltimo ? "   │   " : "       "));
            exibirRec(no.esquerda, p, false, false);
        }
    }
}
