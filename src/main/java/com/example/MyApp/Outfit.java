import java.util.List;

public class Outfit {
    private String name;
    private List<Clothing> clothes;
    private List<Food> foods; // 也可以搭配食物

    public Outfit(String name, List<Clothing> clothes, List < Food > foods) {
    this.name = name;
    this.clothes = clothes;
    this.foods = foods;
}

@Override
public String toString() {
        StringBuilder sb = new StringBuilder();
    sb.append("--- 既定搭配: '").append(name).append("' ---\n");
    if (clothes != null && !clothes.isEmpty()) {
        sb.append("  衣物部分:\n");
        clothes.forEach(c -> sb.append("    - ").append(c.getName()).append("\n"));
    }
    if (foods != null && !foods.isEmpty()) {
        sb.append("  食物部分:\n");
        foods.forEach(f -> sb.append("    - ").append(f.getName()).append("\n"));
    }
    return sb.toString();
}
}