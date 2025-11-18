import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * A simple calendar that stores information about weekends and holidays
 * using instances of an inner class.
 */
public class Calendar {
    private final List<MarkedDay> markedDays = new ArrayList<>();

    /**
     * Adds a new holiday entry to the calendar.
     *
     * @param date        the calendar date
     * @param description a description of the holiday
     * @return the created {@link MarkedDay} entry
     */
    public MarkedDay addHoliday(LocalDate date, String description) {
        Objects.requireNonNull(date, "date");
        Objects.requireNonNull(description, "description");
        return addEntry(date, description, DayCategory.HOLIDAY);
    }

    /**
     * Marks a date as a weekend with a default description.
     *
     * @param date the calendar date
     * @return the created {@link MarkedDay} entry
     */
    public MarkedDay addWeekend(LocalDate date) {
        return addWeekend(date, "Weekend");
    }

    /**
     * Marks a date as a weekend with a custom description.
     *
     * @param date        the calendar date
     * @param description a description of the weekend day
     * @return the created {@link MarkedDay} entry
     */
    public MarkedDay addWeekend(LocalDate date, String description) {
        Objects.requireNonNull(date, "date");
        Objects.requireNonNull(description, "description");
        return addEntry(date, description, DayCategory.WEEKEND);
    }

    /**
     * Returns all days marked as holidays.
     */
    public List<MarkedDay> getHolidays() {
        return markedDays.stream()
                .filter(MarkedDay::isHoliday)
                .sorted(Comparator.comparing(MarkedDay::date))
                .collect(Collectors.toList());
    }

    /**
     * Returns all days marked as weekends.
     */
    public List<MarkedDay> getWeekends() {
        return markedDays.stream()
                .filter(MarkedDay::isWeekend)
                .sorted(Comparator.comparing(MarkedDay::date))
                .collect(Collectors.toList());
    }

    /**
     * Returns all marked days sorted by date.
     */
    public List<MarkedDay> getAllMarkedDays() {
        return markedDays.stream()
                .sorted(Comparator.comparing(MarkedDay::date))
                .collect(Collectors.toList());
    }

    private MarkedDay addEntry(LocalDate date, String description, DayCategory category) {
        MarkedDay entry = new MarkedDay(date, description, category);
        markedDays.add(entry);
        return entry;
    }

    /**
     * Inner class describing a calendar day that has been marked as a weekend or holiday.
     */
    public class MarkedDay {
        private final LocalDate date;
        private final String description;
        private final DayCategory category;

        private MarkedDay(LocalDate date, String description, DayCategory category) {
            this.date = date;
            this.description = description;
            this.category = category;
        }

        public LocalDate date() {
            return date;
        }

        public String description() {
            return description;
        }

        public DayCategory category() {
            return category;
        }

        public boolean isHoliday() {
            return category == DayCategory.HOLIDAY;
        }

        public boolean isWeekend() {
            return category == DayCategory.WEEKEND;
        }

        @Override
        public String toString() {
            return "%s (%s) - %s".formatted(date, category.displayName(), description);
        }
    }

    /**
     * Type of day stored in the calendar.
     */
    public enum DayCategory {
        WEEKEND("Weekend"),
        HOLIDAY("Holiday");

        private final String displayName;

        DayCategory(String displayName) {
            this.displayName = displayName;
        }

        public String displayName() {
            return displayName;
        }
    }
}
