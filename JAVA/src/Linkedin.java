import java.util.Scanner;

public class Linkedin{
    // public static void main(String args[]){
    //     System.out.println("Antes do Alarme");
    //     alarmeHoraDoLanche();
    //     System.out.println("Depois do Alarme!");
    //     double media = calcularMedia(8,4,7);

    //     if(media >= 6){
    //         System.out.println("Aprovado com média: " + media);
    //     } else {
    //         System.out.println("Reprovado com média: " + media);
    //     }
    // }

    // public static void alarmeHoraDoLanche() {
    //     System.out.println("Hora do lanche!");
    // }

    // public static double calcularMedia(double nota1, double nota2, double nota3) {
    //     double media = (nota1 + nota2 + nota3)/ 3;
    //     return media;
    // }

    // public static double Trabalhador(double HorasTrabalhadas, double ValorHora) {
    //     double Salario;
    //     Salario = HorasTrabalhadas * ValorHora;
    //     return Salario;
    // }

    // public static void main(String[] args) {
    //     double horas = Trabalhador(40,20);
    //     System.out.println("Salário do trabalhador: " + horas);
    // }

    public static void main(String args[]){
        App app1 = new App("Leonardo", "Leo222425!", "leonardoranuci17@gmail.com");
        App app2 = new App("joao", "jao222425!", "joao17@gmail.com");
        App app3= new App("lucas", "luc222425!", "lucas22@gmail.com");
        
        app1.IsAtivo = true;
        System.out.println("Nome: "+app1.nome);
        System.out.println("Email: "+app1.email);
        System.out.println("Password: "+app1.password);
        System.out.println("Esta ativo? " + app1.IsAtivo());

        app1.IsAtivo = true;

        System.out.println("Nome: "+app2.nome);
        System.out.println("Email: "+app2.email);
        System.out.println("Password: "+app2.password);
        System.out.println("Esta ativo? " + app2.IsAtivo());

        System.out.println("Nome: "+app3.nome);
        System.out.println("Email: "+app3.email);
        System.out.println("Password: "+app3.password);
        System.out.println("Esta ativo? " + app3.IsAtivo());
    }
}