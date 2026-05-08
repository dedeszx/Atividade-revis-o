public class A {
    public static void main(String[] args) throws Exception {
        int n = 5;
        System.out.println("Triângulo de Asteriscos:");
        for (int i = 5; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
