import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class DateDifference {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введіть дату у форматі yyyy-MM-dd:");
        String input = scanner.nextLine();

        // Формат дати
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try {
            LocalDate userDate = LocalDate.parse(input, formatter);
            LocalDate today = LocalDate.now();

            long daysDiff = ChronoUnit.DAYS.between(today, userDate);

            if (daysDiff > 0) {
                System.out.println("Дата у майбутньому через " + daysDiff + " дні(днів)");
            } else if (daysDiff < 0) {
                System.out.println("Дата у минулому " + Math.abs(daysDiff) + " дні(днів) тому");
            } else {
                System.out.println("Дата є сьогодні");
            }
        } catch (Exception e) {
            System.out.println("Невірний формат дати. Використовуйте yyyy-MM-dd.");
        }
    }
}
