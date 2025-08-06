public class Clothing extends Item {
    public enum ClothingType { 上衣, 裤子, 夹克, 鞋子, 配饰 }
public enum Season { 春季, 夏季, 秋季, 冬季, 全年 }

    private ClothingType type;
    private String color;
    private String brand;
    private Season season;

    public Clothing(String name, String description, ClothingType type, String color, String brand, Season season) {
    super(name, description);
    this.type = type;
    this.color = color;
    this.brand = brand;
    this.season = season;
}
    
    public Season getSeason() {
    return season;
}

@Override
public String toString() {
    return "衣物 [" + super.toString() + ", 类型: " + type + ", 颜色: '" + color + "', 品牌: '" + brand + "', 季节: " + season + ']';
}
}