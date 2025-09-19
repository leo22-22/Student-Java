import javax.swing.*;
import java.io.*;
public class Exercicio1{
    public static void main(String[] args){
        JFileChooser arq = new JFileChooser();
        arq.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        arq.setDialogTitle("Selecione o diretório: ");

        if(arq.showOpenDialog(null) == JFileChooser.APPROVE_OPTION){
            File pasta = arq.getSelectedFile();
            String palavra = JOptionPane.showInputDialog("Digite a palavra-chave: ");

            File[] arquivos = pasta.listFiles((dir, name) -> 
                name.endsWith(".py") || name.endsWith(".java") || name.endsWith(".cpp") || name.endsWith(".js"));
        
            StringBuilder resultado = new StringBuilder();
            for(File past : arquivos){
                try(BufferedReader enc = new BufferedReader(new FileReader(past))){
                    String linha;
                    while((linha = enc.readLine())!=null){
                        if(linha.contains(palavra)){
                            resultado.append(past.getName()).append("\n");
                            break;
                        }
                    }
                }catch(IOException e){
                    JOptionPane.showMessageDialog(null, "Erro ao ler arquivo: " + arquivos.length+"\n"+e.getMessage(), "Erro de leitura",JOptionPane.ERROR_MESSAGE);
                }
            }
            JOptionPane.showMessageDialog(null, resultado.length()>0 ?
                "Palavra encontrada nos seguintes arquivos:\n" + resultado :
                "Palavra não encontrada em nenhum arquivo.");
        }
    }
}