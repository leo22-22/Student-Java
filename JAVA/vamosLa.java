import java.util.Scanner;

public class vamosLa{
    private String [] nome;
    private int [] idade;
    private String [] cidade;
    private String [] conjuge;
    private String [] filhos;

    private vamosLa(int tamanho){
        nome = new String[tamanho];
        idade = new int[tamanho];
        cidade = new String[tamanho];
        conjuge = new String[tamanho];
        filhos = new String[tamanho];

        for (int i = 0; i < tamanho; i++) {
            nome[i] = "";
            idade[i] = 0;
            cidade[i] = "";
            conjuge[i] = "";
            filhos[i] = "";
        }
    }

    public static vamosLa criar(int tamanho){
        return new vamosLa(tamanho);
    }

    public void setNome(int index, String nome) {
        this.nome[index] = nome;
    }

    public String getNome(int index) {
        return this.nome[index];
    }

    public void setIdade(int index, int idade) {
        this.idade[index] = idade;
    }

    public int getIdade(int index) {
        return this.idade[index];
    }

    public void setCidade(int index, String cidade) {
        this.cidade[index] = cidade;
    }

    public String getCidade(int index) {
        return this.cidade[index];
    }

    public void setConjuge(int index, String conjuge) {
        this.conjuge[index] = conjuge;
    }

    public String getConjuge(int index) {
        return this.conjuge[index];
    }

    public void setFilhos(int index, String filhos) {
        this.filhos[index] = filhos;
    }

    public String getFilhos(int index) {
        return this.filhos[index];
    }

    public class Pessoa {
        private String nome;
        private int idade;
        private String cidade;
        private String conjuge;
        private String filhos;

        public Pessoa(String nome, int idade, String cidade, String conjuge, String filhos) {
            this.nome = nome;
            this.idade = idade;
            this.cidade = cidade;
            this.conjuge = conjuge;
            this.filhos = filhos;
        }

        // Getters
        public String getNome() { return nome; }
        public int getIdade() { return idade; }
        public String getCidade() { return cidade; }
        public String getConjuge() { return conjuge; }
        public String getFilhos() { return filhos; }
    }

    public static void main(String args[]){
        vamosLa familia = vamosLa.criar(5);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite os dados da família:");
        for(int i=0; i<5; i++){
            System.out.print("Nome: ");
            familia.setNome(i, scanner.nextLine());
            System.out.print("Idade: ");
            familia.setIdade(i, Integer.parseInt(scanner.nextLine()));
            System.out.print("Cidade: ");
            familia.setCidade(i, scanner.nextLine());
            System.out.print("Conjuge: ");
            familia.setConjuge(i, scanner.nextLine());
            System.out.print("Filhos: ");
            familia.setFilhos(i, scanner.nextLine());
        }

        System.out.println("LISTA FAMILIAR");
        for(int j=0; j<5; j++){
            System.out.println("Nome: " + familia.getNome(j));
            System.out.println("Idade: " + familia.getIdade(j));
            System.out.println("Cidade: " + familia.getCidade(j));
            System.out.println("Conjuge: " + familia.getConjuge(j));
            System.out.println("Filhos: " + familia.getFilhos(j));
            System.out.println("-------------------");
        }
    }
}