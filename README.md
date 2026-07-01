<div align="center">

# 🌳 Árvore Binária de Busca

**Implementação completa em Java com menu interativo no terminal**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Estrutura de Dados](https://img.shields.io/badge/Estrutura_de_Dados-0D1117?style=for-the-badge&logo=databricks&logoColor=white)
![Status](https://img.shields.io/badge/Status-Conclu%C3%ADdo-2ea44f?style=for-the-badge)

---

*Trabalho de recuperação — Estrutura de Dados I*

</div>

<br>

## 📌 Sobre

Projeto que implementa uma **Árvore Binária de Busca (BST)** do zero em Java puro, com operações fundamentais e visualização gráfica da árvore direto no terminal.

<br>

## ⚙️ Funcionalidades

| # | Função | Descrição |
|:-:|--------|-----------|
| 1 | **Inserir** | Adiciona valores à árvore (aceita múltiplos de uma vez) |
| 2 | **Remover** | Remove nó tratando os 3 casos clássicos (folha, 1 filho, 2 filhos) |
| 3 | **Buscar** | Verifica se um valor existe na árvore |
| 4 | **Percursos** | Exibe pré-ordem, em-ordem e pós-ordem |
| 5 | **Exibir** | Imprime a estrutura visual da árvore no terminal |
| 6 | **Propriedades** | Mostra altura, total de nós, mínimo, máximo e raiz |
| 7 | **Exemplo** | Insere dados prontos `{50, 30, 70, 20, 40, 60, 80}` para teste rápido |

<br>

## 🗂️ Estrutura do Projeto

```
arvoreBinaria/
├── src/
│   ├── No.java                    # Nó da árvore (valor, esquerda, direita)
│   ├── ArvoreBinariaDeBusca.java  # Lógica completa da BST
│   └── Main.java                  # Menu interativo + entrada do usuário
├── arvoreBinaria.iml
├── .gitignore
└── README.md
```

<br>

## 🚀 Como Executar

```bash
# Compilar
javac -d out src/*.java

# Executar
java -cp out Main
```

> **Requisito:** JDK 8 ou superior.

<br>

## 🖥️ Exemplo de Uso

Ao selecionar a opção **7 (Exemplo)**, a seguinte árvore é gerada:

```
          ┌── 80
      ┌── 70
          └── 60
   50 (raiz)
          ┌── 40
      └── 30
          └── 20
```

**Percursos resultantes:**

```
Pré-Ordem:   50 30 20 40 70 60 80
Em-Ordem:    20 30 40 50 60 70 80
Pós-Ordem:   20 40 30 60 80 70 50
```

<br>

## 📐 Casos de Remoção

A remoção trata os **3 casos clássicos** de exclusão em BST:

```mermaid
graph LR
    A["Caso 1 — Folha"] -->|"sem filhos"| R1["Remove direto"]
    B["Caso 2 — 1 Filho"] -->|"substitui pelo filho"| R2["Sobe o filho"]
    C["Caso 3 — 2 Filhos"] -->|"busca sucessor in-order"| R3["Troca + remove sucessor"]
```

<br>

## 🧩 Classes

### `No`
Representa cada nó da árvore com três atributos:
- `int valor` — dado armazenado
- `No esquerda` — referência ao filho esquerdo
- `No direita` — referência ao filho direito

### `ArvoreBinariaDeBusca`
Contém toda a lógica da BST:

| Método | Complexidade |
|--------|:------------:|
| `inserir(int)` | O(h) |
| `remover(int)` | O(h) |
| `buscar(int)` | O(h) |
| `preOrdem()` / `emOrdem()` / `posOrdem()` | O(n) |
| `encontrarMinimo()` / `encontrarMaximo()` | O(h) |
| `altura()` / `contarNos()` | O(n) |
| `exibirArvore()` | O(n) |

> *h = altura da árvore · n = número de nós*

### `Main`
Menu interativo via `Scanner` que conecta todas as operações ao usuário.

<br>

---

<div align="center">

Feito com ☕ Java

</div>
