import java.time.LocalDate;
import java.util.UUID;

public abstract class Item {
    protected String id;
    protected String name;
    protected String description;
    protected LocalDate dateAdded;

    public Item(String name, String description) {
        this.id = UUID.randomUUID().toString(); // 自动生成唯一ID
        this.name = name;
        this.description = description;
        this.dateAdded = LocalDate.now();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", 名称: '" + name + "', 描述: '" + description + "', 添加日期: " + dateAdded;
    }
}