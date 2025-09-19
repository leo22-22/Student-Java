import java.util.Scanner;
public class exercisio4 {
    public static void main(String[] args) {
        try (Scanner leitura = new Scanner (System.in)) {
            String op;
            double pi;
            double raio,base,altura,AC,AT,AQ,AR;
            pi = 3.14;
            System.out.println("a. Calcular área do Circulo");
            System.out.println("b. Calcular área do Triângulo");
            System.out.println("c. Calcular área do Quadrado");
            System.out.println("d. Calcular área do Retângulo");
            op = leitura.nextLine();
            if(op.equals("a") || op.equals("A")){
                raio = leitura.nextDouble();
                AC=pi*Math.pow(raio,2);
                System.out.println("AREA DO CILINDRO: "+AC);
            }else if(op.equals("b") || op.equals("B")){
                base = leitura.nextDouble();
                altura = leitura.nextDouble();
                AT = (base*altura)/2;
                System.out.println("AREA TRIANGULO: "+AT);
            }else if(op.equals("c") || op.equals("C")){
                altura = leitura.nextDouble();
                AQ = altura*altura;
                System.out.println("AREA DO QUADRADO: "+AQ);
            }else if(op.equals("D") || op.equals("d")){
                base = leitura.nextDouble();
                altura = leitura.nextDouble();
                AR = (base*altura);
                System.out.println("AREA DO RETANGULO: "+AR);
            }
        }
    }
    
}