import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.TreeSet;

/** Homework 9: Java Time exercises. */
public class JavaTimeUtil {
    /**
     * Runs the exercises in order, reading dates for tasks 4 and 9.
     * @param args unused
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1. Today: " + today());
        System.out.println("2. Parsed date: " + parseDate());
        String birthDate = "2000-06-15";
        System.out.println("3. Age for " + birthDate + ": " + age(birthDate));

        System.out.println("4. Enter a starting date (yyyy-MM-dd):");
        LocalDate start = readDate(input);
        if (start == null) {
            return;
        }
        System.out.println("After 100 days: " + addHundredDays(start));
        System.out.println("5. System time: " + systemTime());

        System.out.println("6. Current local times");
        printCityTime("Tokyo", "Asia/Tokyo");
        printCityTime("New York", "America/New_York");
        printCityTime("Yerevan", "Asia/Yerevan");

        System.out.println("7. Meeting times");
        printMeetingTimes();

        Duration difference = timeDifference(LocalTime.of(8, 0), LocalTime.of(15, 45));
        System.out.println("8. Difference: " + difference.toHours() + " hours "
                + difference.toMinutes() % 60 + " minutes");

        System.out.println("9. Enter a date to check the weekend (yyyy-MM-dd):");
        LocalDate date = readDate(input);
        if (date == null) {
            return;
        }
        System.out.println(dayType(date));

        System.out.println("10. Available time zone IDs");
        printZoneIds();
    }

    /** @return today's date in the system time zone */
    public static LocalDate today() {
        return LocalDate.now();
    }

    /** @return the date parsed from the given ISO string */
    public static LocalDate parseDate() {
        return LocalDate.parse("2025-12-31");
    }

    /**
     * Calculates the number of completed years since birth.
     * @param birthDate ISO birth date, no later than today
     * @return age in years
     */
    public static int age(String birthDate) {
        return Period.between(LocalDate.parse(birthDate), today()).getYears();
    }

    /**
     * Repeats the prompt after invalid input.
     * @param input scanner that reads one date per line
     * @return a valid date or null at the end of input
     */
    private static LocalDate readDate(Scanner input) {
        while (input.hasNextLine()) {
            try {
                return LocalDate.parse(input.nextLine().trim());
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid date. Try again (yyyy-MM-dd):");
            }
        }
        return null;
    }

    /**
     * @param date starting date
     * @return the date 100 calendar days later
     */
    public static LocalDate addHundredDays(LocalDate date) {
        return date.plusDays(100);
    }

    /** @return the system time to the nearest lower second */
    public static LocalTime systemTime() {
        return LocalTime.now().withNano(0);
    }

    /**
     * Prints a city's current local time.
     * @param city display name
     * @param zoneId valid time zone ID
     */
    public static void printCityTime(String city, String zoneId) {
        ZonedDateTime now = ZonedDateTime.now(ZoneId.of(zoneId));
        System.out.println(city + ": " + now.toLocalTime().withNano(0));
    }

    /** Prints the same meeting instant in three local time zones. */
    public static void printMeetingTimes() {
        LocalDateTime local = LocalDateTime.parse("2025-07-26T14:00");
        ZonedDateTime yerevan = local.atZone(ZoneId.of("Asia/Yerevan"));
        ZonedDateTime london = yerevan.withZoneSameInstant(ZoneId.of("Europe/London"));
        ZonedDateTime losAngeles = yerevan.withZoneSameInstant(ZoneId.of("America/Los_Angeles"));
        System.out.println("Yerevan: " + yerevan.toLocalDateTime());
        System.out.println("London: " + london.toLocalDateTime());
        System.out.println("Los Angeles: " + losAngeles.toLocalDateTime());
    }

    /**
     * @param start first time
     * @param end second time on the same day
     * @return signed duration from start to end
     */
    public static Duration timeDifference(LocalTime start, LocalTime end) {
        return Duration.between(start, end);
    }

    /**
     * @param date date to check
     * @return Saturday, Sunday or Weekday
     */
    public static String dayType(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        if (day == DayOfWeek.SATURDAY) {
            return "Saturday";
        }
        if (day == DayOfWeek.SUNDAY) {
            return "Sunday";
        }
        return "Weekday";
    }

    /** Prints every available time zone ID in alphabetical order. */
    public static void printZoneIds() {
        for (String id : new TreeSet<>(ZoneId.getAvailableZoneIds())) {
            System.out.println(id);
        }
    }
}
