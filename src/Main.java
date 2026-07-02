import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArvoreBinariaDeBusca arvore = new ArvoreBinariaDeBusca();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== ARVORE BINARIA DE BUSCA ===");
            System.out.println("[1] Inserir  [2] Remover  [3] Buscar");
            System.out.println("[4] Percursos  [5] Exibir  [6] Propriedades");
            System.out.println("[7] Exemplo  [0] Sair");
            System.out.print("Opcao: ");

            while (!scanner.hasNextInt()) { scanner.next(); }
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    inserir();
                    break;
                case 2:
                    remover();
                    break;
                case 3:
                    buscar();
                    break;
                case 4:
                    percursos();
                    break;
                case 5:
                    arvore.exibirArvore();
                    break;
                case 6:
                    propriedades();
                    break;
                case 7:
                    exemplo();
                    break;
                case 0:
                    System.out.println("Saindo");
                    break;
                default:
                    System.out.println("opcao invalida");
                    break;
            }
        } while (opcao != 0);
        scanner.close();
    }

    static void inserir() {
        System.out.print("Valores separados por espaco: ");
        scanner.nextLine();
        String linha = scanner.nextLine();

        for (String p : linha.trim().split("\\s+")) {
            try {
                arvore.raiz = arvore.inserir(arvore.raiz, Integer.parseInt(p));
            } catch (NumberFormatException e) {
                System.out.println("   '" + p + "' ignorado.");
            }
        }
        arvore.exibirArvore();
    }

    static void remover() {
        if (arvore.raiz == null) { System.out.println("Arvore vazia!"); return; }
        arvore.exibirArvore();
        System.out.print("Valor para remover: ");
        while (!scanner.hasNextInt()) { scanner.next(); }
        arvore.raiz = arvore.remover(arvore.raiz, scanner.nextInt());
        arvore.exibirArvore();
        System.out.print("   Em-Ordem:   ");
        arvore.emOrdem(arvore.raiz);
        System.out.println();
    }

    static void buscar() {
        if (arvore.raiz == null) { System.out.println("Arvore vazia!"); return; }
        System.out.print("Valor para buscar: ");
        while (!scanner.hasNextInt()) { scanner.next(); }
        int v = scanner.nextInt();
        System.out.println(arvore.buscar(arvore.raiz, v) ? "   ENCONTRADO!" : "   NAO encontrado.");
    }

    static void percursos() {
        if (arvore.raiz == null) { System.out.println("Arvore vazia!"); return; }
        System.out.print("   Pre-Ordem:  ");
        arvore.preOrdem(arvore.raiz);
        System.out.println();
        System.out.print("   Em-Ordem:   ");
        arvore.emOrdem(arvore.raiz);
        System.out.println();
        System.out.print("   Pos-Ordem:  ");
        arvore.posOrdem(arvore.raiz);
        System.out.println();
    }

    static void propriedades() {
        if (arvore.raiz == null) { System.out.println("Arvore vazia!"); return; }
        System.out.println("   Altura:  " + arvore.altura(arvore.raiz));
        System.out.println("   Nos:     " + arvore.contarNos(arvore.raiz));
        System.out.println("   Minimo:  " + arvore.encontrarMinimo(arvore.raiz));
        System.out.println("   Maximo:  " + arvore.encontrarMaximo(arvore.raiz));
        System.out.println("   Raiz:    " + arvore.raiz.valor);
    }

    static void exemplo() {
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80})
            arvore.raiz = arvore.inserir(arvore.raiz, v);
        System.out.println("Exemplo inserido");
        arvore.exibirArvore();
        System.out.print("   Em-Ordem:   ");
        arvore.emOrdem(arvore.raiz);
        System.out.println();
    }
}
