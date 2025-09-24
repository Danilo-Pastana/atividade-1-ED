public class Idades {
    public static void main(String[] args) {
        int[] idades = {10, 30, 16, 29, 19, 15, 25, 13, 40, 18};

        System.out.println("Idades maiores que 18:");
        for (int idade : idades) {
            if (idade > 18) {
                System.out.println(idade);
            }
        }
    }
}
