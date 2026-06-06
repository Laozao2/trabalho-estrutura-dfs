public class No {
    // Atributos do nó: valor, referência para o filho esquerdo e referência para o filho direito
    private int valor;
    private No esquerdo;
    private No direito;

    // Construtor para criar um novo nó com um valor específico
    public No(int valor) {
        this.valor = valor;
        this.esquerdo = null;
        this.direito = null;
    }

    // Getters e Setters para acessar e modificar os atributos do nó
    public int getValor() {
        return valor;
    }

    public No getEsquerdo() {
        return esquerdo;
    }

    public No getDireito() {
        return direito;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public void setEsquerdo(No esquerdo) {
        this.esquerdo = esquerdo;
    }

    public void setDireito(No direito) {
        this.direito = direito;
    }
}
