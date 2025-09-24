public class Notas {
    public static void main(String[] args) {
        double[] notas = {8.0, 7.5, 10.0, 4.5};

        double soma = 0;

        for (double nota : notas) {
            soma += nota;
        }

        double media = soma / notas.length;

        System.out.println("A média das notas é: " + media);
    }
}
