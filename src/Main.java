import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Calendar calendar = new Calendar();

        calendar.addWeekend(LocalDate.of(2024, 10, 12));
        calendar.addWeekend(LocalDate.of(2024, 10, 13));
        calendar.addHoliday(LocalDate.of(2024, 12, 25), "Christmas Day");
        calendar.addHoliday(LocalDate.of(2025, 1, 1), "New Year's Day");

        System.out.println("Holidays:");
        for (Calendar.MarkedDay holiday : calendar.getHolidays()) {
            System.out.println(" - " + holiday);
        }

        System.out.println("\nWeekends:");
        for (Calendar.MarkedDay weekend : calendar.getWeekends()) {
            System.out.println(" - " + weekend);
        }

        System.out.println("\nAll marked days:");
        for (Calendar.MarkedDay day : calendar.getAllMarkedDays()) {
            System.out.println(" - " + day);
        }
    }
}
