public class Arvore {
    // Atributo da árvore: referência para a raiz da árvore
    private No raiz;

    // Construtor para criar uma árvore vazia
    public Arvore() {
        this.raiz = null;
    }

    // Getter para acessar a raiz da árvore
    public No getRaiz() {
        return raiz;
    }

    // Método para inserir um novo valor na árvore
     public void inserirNo(int valor) {
        No novoNo = new No(valor);
        raiz = inserirNo(raiz, novoNo);
    }

    // Método recursivo para inserir um novo nó na posição correta da árvore
    private No inserirNo(No atual, No novoNo) {
        if(atual == null) {
            return novoNo;
        }

        if (novoNo.getValor() < atual.getValor()) {
            atual.setEsquerdo(inserirNo(atual.getEsquerdo(), novoNo));
        } else {
            atual.setDireito(inserirNo(atual.getDireito(), novoNo));
        }
        return atual;
    }

    // Método pré-ordem: processa o nó atual, depois o filho esquerdo e por último o filho direito
    public void dfsPreOrdem(No atual) {
        if (atual == null) return; // Condição de parada para a recursão: se o nó atual for nulo, retorna sem fazer nada
        
        System.out.print(atual.getValor() + " "); // Processa o nó atual
        dfsPreOrdem(atual.getEsquerdo()); // Chama recursivamente para o filho esquerdo
        dfsPreOrdem(atual.getDireito()); // Chama recursivamente para o filho direito
    }

    // Método em-ordem: processa o filho esquerdo, depois o nó atual e por último o filho direito
    public void dfsEmOrdem(No atual) {
        if (atual == null) return; // Condição de parada para a recursão: se o nó atual for nulo, retorna sem fazer nada
        
        dfsEmOrdem(atual.getEsquerdo()); // Chama recursivamente para o filho esquerdo
        System.out.print(atual.getValor() + " "); // Processa o nó atual
        dfsEmOrdem(atual.getDireito()); // Chama recursivamente para o filho direito
    }

    // Método pós-ordem: processa o filho esquerdo, depois o filho direito e por último o nó atual
    public void dfsPosOrdem(No atual) {
        if (atual == null) return; // Condição de parada para a recursão: se o nó atual for nulo, retorna sem fazer nada

        dfsPosOrdem(atual.getEsquerdo()); // Chama recursivamente para o filho esquerdo
        dfsPosOrdem(atual.getDireito()); // Chama recursivamente para o filho direito
        System.out.print(atual.getValor() + " "); // Processa o nó atual
    }
}
