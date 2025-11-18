import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("Лабораторна робота 5\n");

        Calendar calendar = new Calendar();

        calendar.addWeekend(LocalDate.of(2024, 10, 12));
        calendar.addWeekend(LocalDate.of(2024, 10, 13));
        calendar.addHoliday(LocalDate.of(2024, 12, 25), "Різдво");
        calendar.addHoliday(LocalDate.of(2025, 1, 1), "Новий рік");

        System.out.println("Свята:");
        for (Calendar.MarkedDay holiday : calendar.getHolidays()) {
            System.out.println(" - " + holiday);
        }

        System.out.println("\nВихідні:");
        for (Calendar.MarkedDay weekend : calendar.getWeekends()) {
            System.out.println(" - " + weekend);
        }

        System.out.println("\nВсі позначені дні:");
        for (Calendar.MarkedDay day : calendar.getAllMarkedDays()) {
            System.out.println(" - " + day);
        }
    }
}
