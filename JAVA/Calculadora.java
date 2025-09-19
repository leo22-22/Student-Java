public class Calculadora{
    private double resultado;

    public Calculadora() {
        this.resultado = 0.0;
    }
    public double getResultado() {
        return resultado;
    }
    public void setResultado(double resultado) {
        this.resultado = resultado;
    }

    public double somar(double valor, double valor2) {
        resultado = valor + valor2;
        return resultado;
    }

    public double subtrair(double valor, double valor2) {
        resultado = valor - valor2;
        return resultado;
    }

    public double multiplicar(double valor, double valor2) {
        resultado = valor*valor2;
        return resultado;
    }

    public double dividir(double valor, double valor2) {
        if (valor != 0) {
            resultado = valor/valor2;
        } else {
            System.out.println("Erro: Divisão por zero não é permitida.");
        }
        return resultado;
    }

    public void limpar() {
        resultado = 0.0;
    }

    public static void main(String args[]){
        Calculadora calc = new Calculadora();
        calc.somar(10,4);
        System.out.println("Resultado após soma: " + calc.getResultado());
        calc.subtrair(5,15);
        System.out.println("Resultado após subtração: " + calc.getResultado());
        calc.multiplicar(2,4);
        System.out.println("Resultado após multiplicação: " + calc.getResultado());
        calc.dividir(3,9);
        System.out.println("Resultado após divisão: " + calc.getResultado());
        calc.limpar();
        System.out.println("Resultado após limpeza: " + calc.getResultado());
    }
}