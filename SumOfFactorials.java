
package hai;

import java.util.Scanner;

public class SumOfFactorials {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        long sum = 0;

        for (int i = 1; i <= n; i++) {

            System.out.print("Enter number " + i + ": ");
            int num = sc.nextInt();

            long fact = 1;

            for (int j = 1; j <= num; j++) {
                fact = fact * j;
            }

            sum = sum + fact;
        }

        System.out.println("Sum of factorials = " + sum);

        sc.close();
    }
}
