import java.util.Random;

public class Dado{
    private int numFaces;
    public Dado(int numFaces) {
        this.numFaces = numFaces;
    }
    public int getNumFaces() {
        return numFaces;
    }
    public void setNumFaces(int numFaces) {
        this.numFaces = numFaces;
    }

    public boolean lancar(){
        Random r = new Random();
        if(numFaces>1){
            int resultado = r.nextInt(numFaces)+1;
            System.out.println("Resultado do lançamento: " + resultado);
            return true;
        }else{
            System.out.println("Erro: O dado deve ter mais de uma face.");
            return false;
        }
    }
    public static void main(String args[]){
        Dado dado = new Dado(10);
        dado.lancar();
    }
}