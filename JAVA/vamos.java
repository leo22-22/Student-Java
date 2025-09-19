// Pessoa.java
public class vamosLaArqui {
    private String nome;
    private int idade;
    private String cidade;
    private String conjuge;
    private String filhos; // Ainda uma String, mas poderia ser um array se você quiser listar múltiplos filhos individualmente

    // Construtor para criar um objeto Pessoa
    public Pessoa(String nome, int idade, String cidade, String conjuge, String filhos) {
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
        this.conjuge = conjuge;
        this.filhos = filhos;
    }

    // Métodos Getters para acessar os atributos
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getCidade() {
        return cidade;
    }

    public String getConjuge() {
        return conjuge;
    }

    public String getFilhos() {
        return filhos;
    }

    // Opcional: Métodos Setters para modificar os atributos depois que a pessoa for criada
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setConjuge(String conjuge) {
        this.conjuge = conjuge;
    }

    public void setFilhos(String filhos) {
        this.filhos = filhos;
    }

    // Método toString para facilitar a impressão dos dados da pessoa
    @Override
    public String toString() {
        return "Nome: " + nome + "\n" +
               "Idade: " + idade + "\n" +
               "Cidade: " + cidade + "\n" +
               "Cônjuge: " + conjuge + "\n" +
               "Filhos: " + filhos;
    }
}