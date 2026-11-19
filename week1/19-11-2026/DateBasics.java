import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

// 19 Nov 2026 - Java Date and Time API (java.time)

public class DateBasics {

    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println("Today: " + today);
        System.out.println("Time: " + now.withNano(0));
        System.out.println("DateTime: " + dateTime.withNano(0));

        LocalDate joining = LocalDate.of(2026, 11, 16);
        System.out.println("Joining date: " + joining + " (" + joining.getDayOfWeek() + ")");
        System.out.println("Plus 30 days: " + joining.plusDays(30));
        System.out.println("Minus 1 month: " + joining.minusMonths(1));
        System.out.println("Leap year? " + joining.isLeapYear());

        LocalDate birthday = LocalDate.of(2005, 6, 15);
        Period age = Period.between(birthday, today);
        System.out.println("Age: " + age.getYears() + " years " + age.getMonths() + " months");

        long days = ChronoUnit.DAYS.between(joining, today);
        System.out.println("Days since joining: " + days);

        Duration shift = Duration.between(LocalTime.of(9, 30), LocalTime.of(18, 0));
        System.out.println("Shift length: " + shift.toHours() + "h " + shift.toMinutesPart() + "m");

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println("Formatted: " + today.format(fmt));
        System.out.println("Parsed: " + LocalDate.parse("25-12-2026", fmt));

        DayOfWeek dow = today.getDayOfWeek();
        boolean weekend = dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY;
        System.out.println("Weekend today? " + weekend);
    }
}
