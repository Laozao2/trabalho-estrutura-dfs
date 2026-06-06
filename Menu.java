import java.util.Random;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        // Criando instâncias necessárias: Scanner para entrada do usuário, Random para geração de números aleatórios e Arvore para manipulação da árvore binária
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        Arvore arvore = new Arvore(); 

        int opcao = -1; // Variável para armazenar a opção escolhida pelo usuário. Inicializada com -1 para entrar no loop.

        while (opcao != 0) { // Loop principal do programa, que continua até o usuário escolher a opção 0 para sair
            System.out.println("\n=================================");
            System.out.println("   ANALISADOR EXPERIMENTAL DFS   ");
            System.out.println("=================================");
            System.out.println("1. Inserir Números em Massa");
            System.out.println("2. Executar DFS - Pré-Ordem");
            System.out.println("3. Executar DFS - Em-Ordem");
            System.out.println("4. Executar DFS - Pós-Ordem");
            System.out.println("5. Limpar Árvore");
            System.out.println("0. Sair do Programa");
            System.out.print("Escolha uma opção: ");
            
            opcao = sc.nextInt();

            switch (opcao) {
                case 1: // Opção para inserir números em massa na árvore
                    System.out.println("\n--- SUBMENU: QUANTIDADE DE ELEMENTOS ---");
                    System.out.println("1. Inserir 100 números");
                    System.out.println("2. Inserir 1.000 números");
                    System.out.println("3. Inserir 10.000 números");
                    System.out.print("Escolha a quantidade (1, 2 ou 3): ");
                    int subOpcao = sc.nextInt();
                    
                    int qtd = 0;
                    if (subOpcao == 1) qtd = 100;
                    else if (subOpcao == 2) qtd = 1000;
                    else if (subOpcao == 3) qtd = 10000;

                    // Verificando se a opção escolhida é válida e, se for, gerando e inserindo os números aleatórios na árvore
                    if (qtd != 0) {
                        System.out.println("Gerando e inserindo " + qtd + " números aleatórios...");
                        for (int i = 0; i < qtd; i++) {
                            arvore.inserirNo(random.nextInt(10000)); // Gerando números aleatórios entre 0 e 9999
                        }
                        System.out.println("Sucesso! Carga de dados concluída.");
                    } else {
                        System.out.println("Opção inválida no submenu!");
                    }
                    break;

                case 2: // Opção para executar a DFS em pré-ordem. Verifica se a árvore está vazia antes de tentar percorrê-la e, se não estiver, executa a DFS e mede o tempo gasto.
                    if (arvore.getRaiz() == null) {
                        System.out.println("A árvore está vazia! Insira elementos primeiro.");
                    } else {
                        System.out.println("\n--- Executando DFS Pré-Ordem ---");
                        long tempoInicial = System.nanoTime();
                        arvore.dfsPreOrdem(arvore.getRaiz());
                        long tempoFinal = System.nanoTime();

                        long totalNano = tempoFinal - tempoInicial; // Calculando o tempo total gasto em nanossegundos
                        long milissegundos = totalNano / 1_000_000; // Convertendo o tempo total de nanossegundos para milissegundos
                        long nanosRestantes = totalNano % 1_000_000; // Calculando os nanossegundos restantes após a conversão para milissegundos

                        System.out.println("\n\nTempo gasto: " + milissegundos + "ms e " + nanosRestantes + "ns");
                    }
                    break;

                case 3: // Opção para executar a DFS em ordem.
                    if (arvore.getRaiz() == null) {
                        System.out.println("A árvore está vazia! Insira elementos primeiro.");
                    } else {
                        System.out.println("\n--- Executando DFS Em-Ordem ---");
                        long tempoInicial = System.nanoTime();
                        arvore.dfsEmOrdem(arvore.getRaiz());
                        long tempoFinal = System.nanoTime();

                        long totalNano = tempoFinal - tempoInicial; 
                        long milissegundos = totalNano / 1_000_000;
                        long nanosRestantes = totalNano % 1_000_000;

                        System.out.println("\n\nTempo gasto: " + milissegundos + "ms e " + nanosRestantes + "ns");
                    }
                    break;

                case 4: // Opção para executar a DFS em pós-ordem.
                    if (arvore.getRaiz() == null) {
                        System.out.println("A árvore está vazia! Insira elementos primeiro.");
                    } else {
                        System.out.println("\n--- Executando DFS Pós-Ordem ---");
                        long tempoInicial = System.nanoTime();
                        arvore.dfsPosOrdem(arvore.getRaiz());
                        long tempoFinal = System.nanoTime();

                        long totalNano = tempoFinal - tempoInicial;
                        long milissegundos = totalNano / 1_000_000;
                        long nanosRestantes = totalNano % 1_000_000;

                        System.out.println("\n\nTempo gasto: " + milissegundos + "ms e " + nanosRestantes + "ns");
                    }
                    break;

                case 5: // Opção para limpar a árvore. Para "limpar" a árvore, simplesmente criamos uma nova instância de Arvore, o que efetivamente descarta a estrutura antiga.
                    arvore = new Arvore(); 
                    System.out.println("Árvore reiniciada e limpa com sucesso!");
                    break;

                case 0: // Opção para sair do programa.
                    System.out.println("Saindo... Até a próxima!");
                    break;

                default: // Caso o usuário escolha uma opção inválida, exibe uma mensagem de erro.
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
        sc.close();
    }
}