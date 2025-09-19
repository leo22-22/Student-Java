package main;

public class StringUtil {
    public static String CriarVogais(){
        return "AEIOU";
    }

    static String CriarConsoantes(){
        String vogais = "AEIOU";
        String consoantes = "";

        for (char letra = 'B'; letra <= 'Z'; letra++){
            if(!vogais.contains("" + letra))
                consoantes += letra;
        }

        return consoantes;

    }
}
