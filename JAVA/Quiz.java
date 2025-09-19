import java.util.*;
public class Quiz {
    public static void main(String args []){
        String pergunta = "Qual é a capital da França?";
        String respostaCorreta = "Paris";
        String RespostaErrada = "Londres";  
        String RespostaErrada2 = "Berlim";
        String RespostaErrada3 = "Madrid";

        System.out.println("Pergunta: " + pergunta);
        System.out.println("1 - " + respostaCorreta);
        System.out.println("2 - " + RespostaErrada);
        System.out.println("3 - " + RespostaErrada2);   
        System.out.println("4 - " + RespostaErrada3);
        System.out.print("Digite o número da resposta correta: ");
        Scanner scanner = new Scanner(System.in);
        int respostaUsuario = scanner.nextInt();
        if(respostaUsuario == 1){
            System.out.println("Resposta correta! A capital da França é Paris.");
        } else {
            System.out.println("Resposta incorreta. A capital da França é "+ respostaCorreta + ".");
        }
    }
}
