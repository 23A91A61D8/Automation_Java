// How to select a Date Dynamically
import java.time.LocalDate;

public class DateDemo {

    public static void main(String[] args) {

        LocalDate today = LocalDate.now();

        LocalDate futureDate = today.plusDays(5);

        System.out.println("Today: " + today);

        System.out.println("Future Date: " + futureDate);
    }
}
// output
// Today: 2026-12-14
//Future Date: 2026-12-19
