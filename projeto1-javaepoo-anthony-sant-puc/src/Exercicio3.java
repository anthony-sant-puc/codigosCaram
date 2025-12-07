import java.util.Scanner;

public class Exercicio3 {
    static double[] lerNotas(int quantidade, double valorMaximo, Scanner teclado){
        double[] vetor = new double[quantidade];
        for (int i = 0; i < vetor.length; i++) {
            System.out.println("Digite a "+(i+1)+"ª nota: ");
            vetor[i] = Double.parseDouble(teclado.nextLine());
        }
        return vetor;
    }
    static double calcMediaPonderada(double[] notas, double peso, double maximo){
        double soma = 0;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }
        double media = soma/notas.length;
        double ponderado = media/maximo;
        return ponderado * peso;
    }
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double [] exercicios = lerNotas(4, 10, teclado);
        double [] provas = lerNotas(2, 100, teclado);
        double [] trabalhos = lerNotas(1, 20, teclado);
        double notaExerc = calcMediaPonderada(exercicios, 0.2, 10);
        double notaProva = calcMediaPonderada(provas, 0.6, 100);
        double notaTrab = calcMediaPonderada(trabalhos, 0.2, 20);
        double notaFinal = (notaExerc + notaProva + notaTrab) * 100;
        System.out.printf("A nota final é: %.2f", notaFinal);
    }
}
