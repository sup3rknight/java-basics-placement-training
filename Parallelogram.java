
package hai;

public class Parallelogram {
    public static void main(String[] args) {

        int rows = 4;
        int cols = 6;

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }

            for (int k = 1; k <= cols; k++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
