public class Livro{
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;

    public Livro(String titulo, String autor, int anoPublicacao){
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getAnoPublicacao() {
        return anoPublicacao;
    }
    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
    public boolean isDisponivel() {
        return disponivel;
    }
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public boolean emprestar(){
        if(disponivel){
            disponivel = false;
            System.out.println("Livro emprestado com sucesso!");
        } else {
            System.out.println("Livro não disponível para empréstimo.");
        }
        return disponivel;
    }

    public void devolver(){
        if(disponivel == true){
            System.out.println("Livro já está disponível.");
        } else {
            disponivel = true;
            System.out.println("Livro devolvido com sucesso!");
        }
    }
    public void exibirDetalhes(){
        System.out.println("Detalhes do Livro:");
        System.out.println("Título: " + titulo);   
        System.out.println("Autor: " + autor);
        System.out.println("Ano de Publicação: " + anoPublicacao);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
    }

    public static void main(String args[]){
        Livro livro = new Livro("Santos o Maior" , "Pele", 1990);
        Livro livro2 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943);
        livro.exibirDetalhes();
        livro2.exibirDetalhes();
        livro.emprestar();
        livro2.emprestar();
        livro.devolver();
        livro2.devolver();
        livro.exibirDetalhes();
        livro2.exibirDetalhes();
    }
}