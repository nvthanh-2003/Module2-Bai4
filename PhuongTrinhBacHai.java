import java.util.Scanner;

public class PhuongTrinhBacHai {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        double a = scanner.nextDouble();
        System.out.print("Enter b number:");
        double b = scanner.nextDouble();
        System.out.print("Enter c number:");
        double c = scanner.nextDouble();

        QuadraticEquation quadraticEquation = new QuadraticEquation(a, b, c);
        if (quadraticEquation.getDiscriminant() >= 0) {
            System.out.println("The roots are: " + quadraticEquation.getRoot1() + " and " + quadraticEquation.getRoot2());
        }
        else if (quadraticEquation.getDiscriminant() == 0) {
            System.out.println("The root is: " + quadraticEquation.getRoot1());
        }
        else {
            System.out.println("The equation has no real roots");
        }
    }
}
