public class Notas {
    public static void main(String[] args) {
        // Criando um vetor com 4 notas
        double[] notas = {8.0, 7.5, 10.0, 4.5};

        double soma = 0;

        // Somando todas as notas
        for (double nota : notas) {
            soma += nota;
        }

        // Calculando a média
        double media = soma / notas.length;

        // Exibindo a média
        System.out.println("A média das notas é: " + media);
    }
}
