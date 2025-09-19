public class Metodos {
    private float[][] provas;
    private int tamanhoAtual;
    private boolean status;

    public Metodos(int capacidade) {
        this.provas = new float[capacidade][capacidade];
        this.tamanhoAtual = 0;
        this.status = true; 
    }

    public boolean adicionar(float nota){
        for(int i=0;i<provas.length;i++){
            provas[i][tamanhoAtual] = nota;
            tamanhoAtual++;
        }
    }
}
