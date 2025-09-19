import java.util.Random;
import java.util.Scanner;
// public class exercisio1a {
//     public static void main(String[] args) {
//         try(Scanner leitura = new Scanner(System.in)){
//             String nome;
//             String vogais="AEIOU";
//             String consoante="";
//             int cont = 0;
//             int v=0;
//             int c=0;
//             boolean pal = true;
//             String digitos="0123456789";
//             String uno="uno";
//             String ste="ste";
//             System.out.println("Digite um nome: ");
//             nome = leitura.nextLine();
//             for(int i=0;i<nome.length();i++){
//                 cont++;
//             }
//             System.out.println(nome+" tem "+cont+" letras");
//             nome = nome.toUpperCase();
//             for(int i=0;i<nome.length();i++){
//                 if(vogais.contains(nome.substring(i,i+1).toUpperCase())){
//                     v++;
//                 }else{
//                     c++;
//                 }
//             }
//             System.out.println(nome+" tem "+v+ " vogais");
//             System.out.println(nome+" tem "+c+" consoantes");
            
//             if(nome.toUpperCase().startsWith(uno.toUpperCase())){
//                 System.out.println("Começa com uno");
//             }else{
//                 System.out.println("Não começa com uno");
//             }
//             if(nome.toUpperCase().endsWith(ste.toUpperCase())){
//                 System.out.println("Termina com ste");
//             }else{
//                 System.out.println("Não termina com ste");
//             }
//             if(nome.toUpperCase().contains(digitos)){
//                 System.out.println("Contém dígitos");
//             }else{
//                 System.out.println("Não contém dígitos");
//             }
//             int j = nome.length();
//             for(int i=0;i<nome.length()/2;i++){
//                     if(!nome.substring(i,i+1).equals(nome.substring(j-1-i,j-i))){
//                         pal=false;
//                         break;
//                     }
//                 }
//             if (pal){
//                System.out.println(nome+" é palíndromo");
//             }else{
//                 System.out.println(nome+" não é palíndromo");
//             }
//         }
//     }
// }

// public class exercisio2 {
//     public static void main(String[] args) {
//         String nome;
//         String receba ="";
//         System.out.println("Digite um nome: ");
//         Scanner leitura = new Scanner(System.in);
//         nome = leitura.nextLine();
//         if(!nome.isEmpty()){
//             receba += nome.charAt(0);
//         }
//         String[] palavras = nome.split(" ");
//         for(int i=1; i<palavras.length; i++){
//             String palavra = palavras[i].toLowerCase();

//             if(palavra.length()>1 && !isPronomeOuPalavraComum(palavra)){
//                 receba += palavra.charAt(0);
//             }
//         }
//         System.out.println(receba.toUpperCase());
//     }
//     public static boolean isPronomeOuPalavraComum(String palavra) {
//         return palavra.equals("a") || palavra.equals("o") || palavra.equals("e") || palavra.equals("de") || palavra.equals("da") || palavra.equals("do") || palavra.equals("dos") || palavra.equals("das");
//     }
// }

// public class exercisio3 {
//     public static void main(String[] args) {
//         Scanner leitura = new Scanner(System.in);
//         System.out.println("Digite uma frase: ");
//         String frase = leitura.nextLine();
//         String[] palavras = frase.split(" "); //split divide a frase em palavras
//         System.out.println("O total de caracteres é: "+frase.length());
//         System.out.println("O total de palavras é: "+palavras.length);
//     }
// }
// public class exercisio5{
//     public static void main(String[] args) {
//         Scanner leitura = new Scanner(System.in);
//         System.out.println("Digite uma palavra: ");
//         String palavra = leitura.nextLine();
//         char [] letras = palavra.toCharArray();
//         Random random = new Random();

//         for(int i=letras.length-1;i>0;i--){
//             int embaralhado = random.nextInt(i+1);
//             char temp = letras[i];
//             letras[i] = letras[embaralhado];
//             letras[embaralhado] = temp;
//         }
//         String palavraEmbaralhada = new String(letras);
//         System.out.println("Palavra embaralhada: "+palavraEmbaralhada);

//     }
// }

public class exercisio5{
    public static void main(String args []){
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite uma palavra: ");
        String palavra = leitura.nextLine();
        if(palavra.contains("-") && palavra.length()==8){
            System.out.println("PLACA");            
        }else if(palavra.contains("@")){
            System.out.println("EMAIL");
        }else if(palavra.equals("int") || palavra.equals("float") || 
        palavra.equals("double") || palavra.equals("char") || 
        palavra.equals("String") || palavra.equals("boolean")){
            System.out.println("VARIAVEL");
        }else if(palavra.contains(" ")){
            System.out.println("NOME");
        }else{
            System.out.println("DESCONHECIDO");
        }
    }
}
