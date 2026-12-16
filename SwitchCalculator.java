import java.util.Scanner;

public class SwitchCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter calculation (example: 5 + 2): ");

        double a = sc.nextDouble();
        char operator = sc.next().charAt(0);
        double b = sc.nextDouble();

        switch (operator) {
            case '+':
                System.out.println("Result: " + (a + b));
                break;

            case '-':
                System.out.println("Result: " + (a - b));
                break;

            case '*':
                System.out.println("Result: " + (a * b));
                break;

            case '/':
                if (b != 0) {
                    System.out.println("Result: " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            case '%':
                if (b != 0) {
                    System.out.println("Result: " + (a % b));
                } else {
                    System.out.println("Cannot calculate remainder with zero");
                }
                break;

            default:
                System.out.println("Invalid operator");
        }

        sc.close();
    }
}
