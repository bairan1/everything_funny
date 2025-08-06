import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class TravelLog {
    private String id;
    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<String> companions;
    private String journalEntry;
    private List<String> photoPaths; // 模拟照片路径
    private int rating; // 1-5

    public TravelLog(String destination, LocalDate startDate, LocalDate endDate, List<String> companions, String journalEntry, List < String > photoPaths, int rating) {
    this.id = UUID.randomUUID().toString();
    this.destination = destination;
    this.startDate = startDate;
    this.endDate = endDate;
    this.companions = companions;
    this.journalEntry = journalEntry;
    this.photoPaths = photoPaths;
    this.rating = rating;
}

    public long getTravelDurationDays() {
    return ChronoUnit.DAYS.between(startDate, endDate) + 1;
}

@Override
public String toString() {
    return "旅行日志 [ID: " + id + "]\n" +
        "  目的地: '" + destination + "'\n" +
        "  日期: " + startDate + " 到 " + endDate + " (共 " + getTravelDurationDays() + " 天)\n" +
        "  同行伙伴: " + companions + "\n" +
        "  评分: " + "★".repeat(rating) + "☆".repeat(5 - rating) + "\n" +
        "  日记: '" + journalEntry + "'\n" +
        "  照片记录: " + photoPaths;
}
}