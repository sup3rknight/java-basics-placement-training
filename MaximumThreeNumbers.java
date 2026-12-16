import java.util.Scanner;

public class MaximumThreeNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = (a > b) ? a : b;
        max = (max > c) ? max : c;

        System.out.println("Maximum: " + max);

        sc.close();
    }
}
