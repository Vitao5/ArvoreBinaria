public class ArvoreBinariaDeBusca {

    No raiz;

    // === INSERÇÃO ===

    public No inserir(No no, int valor) {
        if (no == null) return new No(valor);

        if (valor < no.valor)
            no.esquerda = inserir(no.esquerda, valor);
        else if (valor > no.valor)
            no.direita = inserir(no.direita, valor);
        else
            System.out.println("   [!] Valor " + valor + " duplicado. Ignorado.");

        return no;
    }

    // === BUSCA ===

    public boolean buscar(No no, int valor) {
        if (no == null) return false;
        if (valor == no.valor) return true;
        return valor < no.valor ? buscar(no.esquerda, valor) : buscar(no.direita, valor);
    }

    // === REMOÇÃO ===

    public No remover(No no, int valor) {
        if (no == null) {
            System.out.println("   [!] Valor " + valor + " nao encontrado.");
            return null;
        }

        if (valor < no.valor) {
            no.esquerda = remover(no.esquerda, valor);
        } else if (valor > no.valor) {
            no.direita = remover(no.direita, valor);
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
            no.direita = remover(no.direita, sucessor);
        }
        return no;
    }

    // === PERCURSOS ===

    public void preOrdem(No no) {
        if (no == null) return;
        System.out.print(no.valor + " ");
        preOrdem(no.esquerda);
        preOrdem(no.direita);
    }

    public void emOrdem(No no) {
        if (no == null) return;
        emOrdem(no.esquerda);
        System.out.print(no.valor + " ");
        emOrdem(no.direita);
    }

    public void posOrdem(No no) {
        if (no == null) return;
        posOrdem(no.esquerda);
        posOrdem(no.direita);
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
        exibir(raiz, "", true, true);
    }

    private void exibir(No no, String prefixo, boolean ehUltimo, boolean ehRaiz) {
        if (no == null) return;

        if (no.direita != null) {
            String p = prefixo + (ehRaiz || ehUltimo ? "       " : "   │   ");
            exibir(no.direita, p, true, false);
        }

        if (ehRaiz)
            System.out.println(prefixo + "   " + no.valor + " (raiz)");
        else
            System.out.println(prefixo + (ehUltimo ? "   ┌── " : "   └── ") + no.valor);

        if (no.esquerda != null) {
            String p = prefixo + (ehRaiz ? "       " : (ehUltimo ? "   │   " : "       "));
            exibir(no.esquerda, p, false, false);
        }
    }
}
