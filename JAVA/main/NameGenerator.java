package main;

public class NameGenerator {

    public static void mostrarNomeAleatorio() {
            String vogais = StringUtil.CriarVogais();
            String consoantes = StringUtil.CriarConsoantes();

            String nome = "";

            for (int i = 0; i < 3; i++) {
                nome += consoantes.charAt((int) (Math.random() * consoantes.length()));
                nome += vogais.charAt((int) (Math.random() * vogais.length()));
            }
            System.out.println(nome);
    }

    public static String gerarNomeAleatorio() {
        String vogais = StringUtil.CriarVogais();
        String consoantes = StringUtil.CriarConsoantes();

        String nome = "";

        for (int i = 0; i < 3; i++) {
            nome += consoantes.charAt((int) (Math.random() * consoantes.length()));
            nome += vogais.charAt((int) (Math.random() * vogais.length()));
        }

        return nome;
    }

    public static String gerarNomeAleatorio(int silabas) {
        String vogais = StringUtil.CriarVogais();
        String consoantes = StringUtil.CriarConsoantes();

        String nome = "";

        for (int i = 0; i < silabas; i++) {
            nome += consoantes.charAt((int) (Math.random() * consoantes.length()));
            nome += vogais.charAt((int) (Math.random() * vogais.length()));
        }

        return nome;
    }

}

