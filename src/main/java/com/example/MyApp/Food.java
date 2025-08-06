import java.time.LocalDate;

public class Food extends Item {
    private LocalDate expiryDate;
    private int calories;

    public Food(String name, String description, LocalDate expiryDate, int calories) {
        super(name, description);
        this.expiryDate = expiryDate;
        this.calories = calories;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(expiryDate);
    }

    @Override
    public String toString() {
        return "食物 [" + super.toString() + ", 过期日期: " + expiryDate + ", 卡路里: " + calories + " kcal" + (isExpired() ? " (已过期!)" : "") + ']';
    }
}