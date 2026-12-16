import java.util.Scanner;

public class TimeValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter time (HH:MM): ");
        String time = sc.nextLine();

        if (time.matches("([01][0-9]|2[0-3]):[0-5][0-9]")) {
            System.out.println("Valid Time");
        } else {
            System.out.println("Invalid Time");
        }

        sc.close();
    }
}
