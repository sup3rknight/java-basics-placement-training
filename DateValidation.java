import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;

public class DateValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter date (dd/MM/yyyy): ");
        String input = sc.nextLine();

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd/MM/uuuu")
                             .withResolverStyle(ResolverStyle.STRICT);

        try {
            LocalDate.parse(input, formatter);
            System.out.println("Valid Date");

        } catch (DateTimeParseException e) {
            System.out.println("Invalid Date");
        }

        sc.close();
    }
}
