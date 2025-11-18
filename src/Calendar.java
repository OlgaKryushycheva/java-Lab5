import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Простий календар, у якому зберігається інформація про свята та вихідні дні
 * використовує сутність з внутрішнім класом.
 */
public class Calendar {
    private final List<MarkedDay> markedDays = new ArrayList<>();

    /**
     * додавання нового свята.
     *
     * @param date        дата календаря
     * @param description опис свята
     * @return створеного {@link MarkedDay}
     */
    public MarkedDay addHoliday(LocalDate date, String description) {
        Objects.requireNonNull(date, "date");
        Objects.requireNonNull(description, "description");
        return addEntry(date, description, DayCategory.HOLIDAY);
    }

    /**
     * позначення дати як вихідного з дефолтним описом.
     *
     * @param date дата календаря
     * @return створеного {@link MarkedDay} entry
     */
    public MarkedDay addWeekend(LocalDate date) {
        return addWeekend(date, "Вихідний день");
    }

    /**
     * Позначення дати як вихідного дня з катомним описом.
     *
     * @param date        календарна дата
     * @param description опис вихідного
     * @return створеного {@link MarkedDay}
     */
    public MarkedDay addWeekend(LocalDate date, String description) {
        Objects.requireNonNull(date, "date");
        Objects.requireNonNull(description, "description");
        return addEntry(date, description, DayCategory.WEEKEND);
    }

    /**
     * Поверенення всіх днів, позначених як свята.
     */
    public List<MarkedDay> getHolidays() {
        return markedDays.stream()
                .filter(MarkedDay::isHoliday)
                .sorted(Comparator.comparing(MarkedDay::date))
                .collect(Collectors.toList());
    }

    /**
     * Поверенення всіх днів, позначених як вихідні.
     */
    public List<MarkedDay> getWeekends() {
        return markedDays.stream()
                .filter(MarkedDay::isWeekend)
                .sorted(Comparator.comparing(MarkedDay::date))
                .collect(Collectors.toList());
    }

    /**
     * Поверенення всіх позначених днів.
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
     * Внутрішній клас, що описує календарний день, позначений як вихідний або свято.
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
     * Тип дня, що зберігається в календарі.
     */
    public enum DayCategory {
        WEEKEND("Вихідний день"),
        HOLIDAY("Свято");

        private final String displayName;

        DayCategory(String displayName) {
            this.displayName = displayName;
        }

        public String displayName() {
            return displayName;
        }
    }
}
