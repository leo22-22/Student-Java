import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import javax.swing.JOptionPane;

public class Exercicio2 {
    public static void main(String[] args) throws IOException {
        String arquivo = "mensagem.txt";
        Path path = Paths.get(arquivo);

        if (Files.exists(path)) {
            List<String> linhas = Files.readAllLines(path);
            if (!linhas.isEmpty()) {
                System.out.println("Última mensagem: " + linhas.get(linhas.size() - 1));
            }
        }

        String mensagem = JOptionPane.showInputDialog("Digite a nova mensagem:");
        LocalDateTime agora = LocalDateTime.now();
        String dataFormatada = agora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        String linha = dataFormatada + " - " + mensagem;

        Files.write(path, Arrays.asList(linha), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
