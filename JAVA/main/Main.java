package main;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {
       /* System.out.println("Exercicio 4\n\n");
        int SEGUNDOS = 3450;
        int HORAS = SEGUNDOS / 3600;
        SEGUNDOS = SEGUNDOS - (3600*HORAS);
        int MINUTOS = SEGUNDOS / 60;
        SEGUNDOS = SEGUNDOS - (60*MINUTOS);


        System.out.printf("Horas: %d \t Minutos: %d \t Segundos: %d", HORAS, MINUTOS, SEGUNDOS);

        System.out.println("Exercicio 5\n\n");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um valor em Metros: ");
        float metros = scanner.nextFloat();

        float milhas = metros/1609.34f;
        float pes = metros/0.3048f;
        float polegadas = metros/0.0254f;

        System.out.println("Milhas:" + milhas);
        System.out.println("Polegadas:" + polegadas);
        System.out.println("Pés: "+pes);

        System.out.println("Digite a quilometragem do carro: ");
        float distancia = scanner.nextFloat();
        System.out.println("Digite quantos litros o carro consume:");
        float litros = scanner.nextFloat();

        float Plitro = distancia/litros;

        if(Plitro<= 6)
        {
            System.out.println("Seu carro é beberrão");
        }
        else if (Plitro <= 12)
        {
            System.out.println("Seu carro é normal");
        }
        scanner.close();*/

        NameGenerator.mostrarNomeAleatorio();
        String nome = NameGenerator.gerarNomeAleatorio();
        System.out.println(nome);
        nome = NameGenerator.gerarNomeAleatorio(2);
        System.out.println(nome);
    }


}