public class App {
    public String nome;
    public String password;
    public String email;
    public boolean ativo;

    public App(String nome, String password, String email){
        this.nome = nome;
        this.password = password;   
        this.email = email;
        this.ativo = ativo;
    }

    public boolean IsAtivo(){
        return ativo;
    }
}
