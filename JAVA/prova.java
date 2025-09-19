import java.util.Arrays;
import java.util.Scanner;
public class prova{
    // public static void main(String args[]){
    //     String txt,txt2;
    //     txt="Unoeste";
    //     int i=0;
    //     System.out.println(txt.charAt(++i));
    //     txt.toUpperCase();
    //     System.out.println(txt);
    //     System.out.println(txt.replaceAll("[aeiou]","#"));
    //     try{
    //         txt2=txt.substring(txt.length()-1,txt.length()+1);
    //     }catch (Exception e){
    //         txt2="Erro";
    //     }
    //     System.out.println(txt2);
    // }

    // public static void main(String[] args) {
    //     Scanner leitura = new Scanner(System.in);
    //     String palavra;
    //     System.out.println("Digite uma palavra:");
    //     palavra = leitura.nextLine();
    //     palavra = palavra.toLowerCase();
    //     int [] frequencia = new int[26];
    //     for(int i=0; i<palavra.length(); i++){
    //         char c = palavra.charAt(i);
    //         if(c >= 'a' && c<='z'){
    //             frequencia[c-'a']++;
    //         }
    //     }
    //     int max=0;
    //     int indice=0;
    //     for(int i=0;i<26;i++){
    //         if(frequencia[i]>max){
    //             max=frequencia[i];
    //             indice=i;
    //         }
    //     }
    //     char letraMaisFrequente = (char) ('a' + indice);
    //     System.out.println("A letra mais frequente é: " + letraMaisFrequente);
    // }


    public static void main(String[] args) {
        int[] serie = gerarSerie(1, 2, 0, 12);
        System.out.println(Arrays.toString(serie));
    }

    public static int[] gerarSerie(int tempInicial, int escala, int ajuste, int n) {
        int[] serie = new int[n];
        int valor = tempInicial;
        for (int i = 0; i < n; i++) {
            serie[i] = valor;
            valor = (valor + ajuste) * escala;
        }
        return serie;
    }
}
