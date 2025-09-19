import java.util.Scanner;

public class extra {
    public static void main(String[] args) {
        try (Scanner leitura = new Scanner(System.in)) {
            String frase = leitura.nextLine(); 

            for (int i = 0; i < frase.length(); i++) {
                System.out.print(frase.charAt(i)); 
                
                if ((i + 1) % 30 == 0) {
                    System.out.println();
                }
            }
        }
    }
}
