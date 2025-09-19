public class MinhaLista {
    private int[] lista; // O array interno que armazenará os elementos
    private int tamanhoAtual; // **Renomeado:** Agora representa o NÚMERO REAL de elementos na lista

    // Construtor: Recebe a CAPACIDADE inicial do array interno
    public MinhaLista(int capacidadeInicial) {
        if (capacidadeInicial <= 0) {
            System.out.println("A capacidade inicial deve ser maior que zero.");
        }
        this.lista = new int[capacidadeInicial];
        this.tamanhoAtual = 0;
    }

    // Adiciona um elemento inteiro na próxima posição disponível.
    // Redimensiona o array interno automaticamente se a capacidade for excedida.
    public boolean adicionar(int elemento) {
        // Verifica se o array interno está cheio
        if (tamanhoAtual == lista.length) {
            // Dobra o tamanho do array interno
            int novaCapacidade = lista.length * 2;
            int[] novaLista = new int[novaCapacidade];

            // Copia os elementos existentes para o novo array
            for (int i = 0; i < tamanhoAtual; i++) {
                novaLista[i] = lista[i];
            }
            this.lista = novaLista; // Atualiza a referência para o novo array
        }

        // Adiciona o elemento na próxima posição disponível
        this.lista[tamanhoAtual] = elemento;
        this.tamanhoAtual++; // Incrementa o número de elementos
        return true; // Retorna true indicando que o elemento foi adicionado com sucesso
    }

    // Retorna o elemento na posição especificada.
    // Lança uma exceção se a posição for inválida.
    public int obter(int posicao) {
        // Verifica se a posição é válida (dentro dos limites dos elementos existentes)
        if (posicao < 0 || posicao >= tamanhoAtual) {
            // Lança uma exceção para indicar um erro de índice
            System.out.println("Posição inválida: " + posicao + ". O tamanho atual da lista é " + tamanhoAtual + ".");
        }
        return this.lista[posicao]; // Retorna o elemento na posição
    }

    // Remove a primeira ocorrência do elemento da lista.
    // Desloca os elementos subsequentes para preencher o espaço.
    // Retorna true se o elemento foi removido, false caso contrário.
    public int remover(int elemento){

        for(int i=0;i<lista.length;i++){
            if(lista[i] == elemento){
            int valorRemovido = lista[i];
            for(int j=i;j<tamanhoAtual;j++){
                lista[j] = lista[j+1];
                }   
            tamanhoAtual--;
            return valorRemovido;
            }
        }
        return elemento;
    }

    // Retorna o número de elementos atualmente inseridos na lista
    public int tamanho() {
        return this.tamanhoAtual;
    }

    // Método auxiliar para testes (não faz parte dos requisitos, mas é útil)
    public void imprimirLista() {
        System.out.print("[");
        for (int i = 0; i < tamanhoAtual; i++) {
            System.out.print(lista[i]);
            if (i < tamanhoAtual - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // Exemplo de uso
    public static void main(String[] args) {
        MinhaLista minhaLista = new MinhaLista(3); // Capacidade inicial de 3

        System.out.println("Tamanho inicial: " + minhaLista.tamanho()); // 0
        minhaLista.adicionar(10);
        minhaLista.adicionar(20);
        minhaLista.adicionar(30);
        System.out.println("Lista após adicionar 3 elementos:");
        minhaLista.imprimirLista(); // [10, 20, 30]
        System.out.println("Tamanho: " + minhaLista.tamanho()); // 3

        System.out.println("\nAdicionando mais um elemento (vai redimensionar):");
        minhaLista.adicionar(40);
        minhaLista.imprimirLista(); // [10, 20, 30, 40]
        System.out.println("Tamanho: " + minhaLista.tamanho()); // 4

        System.out.println("\nObtendo elemento na posição 1: " + minhaLista.obter(1)); // 20
        // System.out.println("Obtendo elemento na posição 10 (inválida):");
        // minhaLista.obter(10); // Isso lançaria uma exceção!

        System.out.println("\nRemovendo elemento 20:");
        boolean removido = minhaLista.remover(20);
        System.out.println("Elemento 20 removido? " + removido); // true
        minhaLista.imprimirLista(); // [10, 30, 40]
        System.out.println("Tamanho: " + minhaLista.tamanho()); // 3

        System.out.println("\nRemovendo elemento 50 (não existe):");
        removido = minhaLista.remover(50);
        System.out.println("Elemento 50 removido? " + removido); // false
        minhaLista.imprimirLista(); // [10, 30, 40]
        System.out.println("Tamanho: " + minhaLista.tamanho()); // 3

        System.out.println("\nRemovendo elemento 40:");
        minhaLista.remover(40);
        minhaLista.imprimirLista(); // [10, 30]
        System.out.println("Tamanho: " + minhaLista.tamanho()); // 2
    }
}