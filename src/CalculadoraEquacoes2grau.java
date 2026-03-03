import java.util.Scanner;

public class CalculadoraEquacoes2grau {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Por favor me informe os valores de a, b e c para a equação ax² + bx + c = 0:");
            System.out.print("Digite o valor de a: ");
            double a = scanner.nextDouble();

            if (a == 0) {
                System.out.println("O valor de 'a' não pode ser zero. Esta não é uma equação de 2º grau.");
                return;
            }

            System.out.print("Digite o valor de b: ");
            double b = scanner.nextDouble();
            System.out.print("Digite o valor de c: ");
            double c = scanner.nextDouble();

            calcularRaizes(a, b, c);

        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Digite apenas números válidos!");
        } finally {
            scanner.close();
        }
    }

    private static void calcularRaizes(double a, double b, double c) {
        double delta = b * b - 4 * a * c;

        if (delta < 0) {
            System.out.println("A equação não possui raízes reais (Δ = " + delta + ")");
        } else if (Math.abs(delta) < 1e-10) {  // Comparação segura para zero
            double raiz = -b / (2.0 * a);
            System.out.println("A equação possui uma raiz real: " + raiz);
        } else {
            double sqrtDelta = Math.sqrt(delta);
            double raiz1 = (-b + sqrtDelta) / (2.0 * a);
            double raiz2 = (-b - sqrtDelta) / (2.0 * a);
            System.out.println("A equação possui duas raízes reais:");
            System.out.println("  x1 = " + raiz1);
            System.out.println("  x2 = " + raiz2);
        }
    }
}
